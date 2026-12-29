package defpackage;

import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.WebSettings;
import android.webkit.WebView;
import j$.util.concurrent.atomic.DesugarAtomicInteger;
import java.net.IDN;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONObject;
import org.telegram.messenger.a;
public final class d0g implements ct4 {
    public static d0g A;
    public static final Object y = new Object();
    public static d0g z;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final ServerSocket i;
    public WebView o;
    public g26 p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public int w;
    public xzf x;
    public final Object a = new Object();
    public final ExecutorService j = Executors.newCachedThreadPool();
    public final ExecutorService k = Executors.newSingleThreadExecutor();
    public final AtomicInteger l = new AtomicInteger(1);
    public final HashMap m = new HashMap();
    public final ArrayDeque n = new ArrayDeque();

    public d0g(wp3 wp3Var, String str, byte[] bArr) {
        String p;
        this.b = wp3Var.c;
        String str2 = wp3Var.a;
        this.c = str2;
        String str3 = wp3Var.b;
        String o = str3.isEmpty() ? "/" : zt6.o("/", str3, "/");
        this.d = o;
        this.e = str;
        String concat = "https://".concat(str2);
        this.f = concat;
        byte[] bArr2 = new byte[32];
        new SecureRandom().nextBytes(bArr2);
        String encodeToString = Base64.encodeToString(bArr2, 11);
        this.h = encodeToString;
        if (str3.isEmpty()) {
            p = "tdesktop-web-proxy-bridge-v1\n".concat(str2);
        } else {
            p = zt6.p("tdesktop-web-proxy-bridge-v2\n", str2, "\n", str3);
        }
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(bArr, "HmacSHA256"));
        StringBuilder n = mob.n(concat, o, "?bridge=", Base64.encodeToString(mac.doFinal(p.getBytes(StandardCharsets.UTF_8)), 11), "#android=");
        n.append(encodeToString);
        this.g = n.toString();
        this.i = new ServerSocket(0, 64, InetAddress.getByName("127.0.0.1"));
    }

    public static byte[] f(String str) {
        byte[] bArr;
        if (str == null) {
            return null;
        }
        String trim = str.trim();
        if ((trim.length() == 32 || trim.length() == 34) && trim.matches("[0-9a-fA-F]+")) {
            int length = trim.length() / 2;
            bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                int i2 = i << 1;
                bArr[i] = (byte) Integer.parseInt(trim.substring(i2, i2 + 2), 16);
            }
        } else {
            try {
                bArr = Base64.decode(trim, 10);
            } catch (Exception unused) {
                return null;
            }
        }
        if (bArr.length != 16 && (bArr.length != 17 || (bArr[0] & 255) != 221)) {
            return null;
        }
        return bArr;
    }

    public static wp3 k(String str) {
        String str2;
        String str3;
        String[] split;
        if (str != null) {
            int indexOf = str.indexOf(47);
            if (indexOf >= 0) {
                str2 = str.substring(0, indexOf);
            } else {
                str2 = str;
            }
            String l = l(str2);
            if (indexOf >= 0) {
                str3 = str.substring(indexOf + 1);
            } else {
                str3 = "";
            }
            if (!TextUtils.isEmpty(l) && str3.length() <= 128) {
                if (!str3.isEmpty()) {
                    for (String str4 : str3.split("/", -1)) {
                        if (!str4.isEmpty() && Character.isLetterOrDigit(str4.charAt(0))) {
                            for (int i = 0; i < str4.length(); i++) {
                                char charAt = str4.charAt(i);
                                if ((charAt < 'A' || charAt > 'Z') && ((charAt < 'a' || charAt > 'z') && ((charAt < '0' || charAt > '9') && charAt != '_' && charAt != '-'))) {
                                    return null;
                                }
                            }
                        } else {
                            return null;
                        }
                    }
                }
                return new wp3(l, str3);
            }
            return null;
        }
        return null;
    }

    public static String l(String str) {
        String[] split;
        if (str == null) {
            return "";
        }
        String trim = str.trim();
        if (trim.endsWith(".")) {
            trim = eu2.n(1, 0, trim);
        }
        try {
            String lowerCase = IDN.toASCII(trim, 2).toLowerCase(Locale.US);
            if (lowerCase.length() <= 253 && lowerCase.indexOf(46) > 0 && !lowerCase.contains(":") && !lowerCase.matches("[0-9.]+")) {
                for (String str2 : lowerCase.split("\\.", -1)) {
                    if (str2.isEmpty() || str2.length() > 63 || str2.startsWith("-") || str2.endsWith("-")) {
                        return "";
                    }
                }
                return lowerCase;
            }
        } catch (Exception unused) {
        }
        return "";
    }

    public static int o(String str, String str2) {
        boolean z2;
        wp3 k = k(str);
        byte[] f = f(str2);
        if (k != null && f != null) {
            try {
                z2 = p0g.a("WEB_MESSAGE_LISTENER");
            } catch (Throwable th) {
                ug4.g(th, true);
                z2 = false;
            }
            if (z2) {
                synchronized (y) {
                    d0g d0gVar = z;
                    if (d0gVar != null && !d0gVar.i.isClosed() && z.b.equals(k.c) && z.e.equals(str2)) {
                        return z.i.getLocalPort();
                    }
                    d0g d0gVar2 = z;
                    if (d0gVar2 != null) {
                        d0gVar2.q();
                        z = null;
                    }
                    try {
                        d0g d0gVar3 = new d0g(k, str2, f);
                        z = d0gVar3;
                        ft ftVar = ft.f;
                        if (ftVar != null) {
                            ftVar.d.add(d0gVar3);
                        }
                        d0gVar3.j.execute(new a0g(d0gVar3, (byte) 1));
                        nm.h3(new a0g(d0gVar3, (byte) 2));
                        return z.i.getLocalPort();
                    } catch (Exception e) {
                        ug4.g(e, true);
                        d0g d0gVar4 = z;
                        if (d0gVar4 != null) {
                            d0gVar4.q();
                            z = null;
                        }
                    }
                }
            }
        }
        return 0;
    }

    public static void p() {
        synchronized (y) {
            d0g d0gVar = z;
            if (d0gVar != null) {
                d0gVar.q();
                z = null;
            }
        }
    }

    @Override
    public final void b() {
        nm.h3(new a0g(this, (byte) 2));
    }

    public final void c() {
        int andUpdate;
        while (true) {
            try {
                Socket accept = this.i.accept();
                accept.setTcpNoDelay(true);
                synchronized (this.a) {
                    if (!this.u && this.m.size() < 64) {
                        while (true) {
                            andUpdate = DesugarAtomicInteger.getAndUpdate(this.l, new Object());
                            if (andUpdate != 0 && !this.m.containsKey(Integer.valueOf(andUpdate))) {
                                break;
                            }
                        }
                        c0g c0gVar = new c0g(andUpdate, accept);
                        this.m.put(Integer.valueOf(andUpdate), c0gVar);
                        if (this.t) {
                            c0gVar.e = true;
                            n(1, andUpdate, null);
                        }
                        this.j.execute(new jxf(this, c0gVar, (byte) 10));
                    } else {
                        try {
                            accept.close();
                        } catch (Exception unused) {
                        }
                    }
                }
            } catch (Exception e) {
                synchronized (this.a) {
                    if (this.u) {
                        return;
                    }
                    ug4.g(e, true);
                    h();
                    return;
                }
            }
        }
    }

    public final void d(c0g c0gVar, boolean z2) {
        boolean z3;
        synchronized (this.a) {
            if (this.m.get(Integer.valueOf(c0gVar.a)) != c0gVar) {
                return;
            }
            this.m.remove(Integer.valueOf(c0gVar.a));
            if (z2 && this.t && c0gVar.e) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.a.notifyAll();
            try {
                c0gVar.b.close();
            } catch (Exception unused) {
            }
            if (z3) {
                n(3, c0gVar.a, null);
            }
        }
    }

    public final void e() {
        boolean z2;
        synchronized (this.a) {
            if (!this.u && this.o == null) {
                ft ftVar = ft.f;
                if (ftVar != null) {
                    if (ftVar.a == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        this.v = true;
                        return;
                    }
                }
                this.v = false;
                g();
                try {
                    WebView webView = new WebView(a.b);
                    this.o = webView;
                    this.q = p0g.a("WEB_MESSAGE_ARRAY_BUFFER");
                    this.r = false;
                    webView.setBackgroundColor(0);
                    WebSettings settings = webView.getSettings();
                    settings.setJavaScriptEnabled(true);
                    settings.setDomStorageEnabled(false);
                    settings.setDatabaseEnabled(false);
                    settings.setAllowFileAccess(false);
                    settings.setAllowContentAccess(false);
                    settings.setCacheMode(2);
                    settings.setJavaScriptCanOpenWindowsAutomatically(false);
                    settings.setSupportMultipleWindows(false);
                    settings.setGeolocationEnabled(false);
                    settings.setMediaPlaybackRequiresUserGesture(true);
                    settings.setMixedContentMode(1);
                    if (Build.VERSION.SDK_INT >= 26) {
                        settings.setSafeBrowsingEnabled(true);
                    }
                    webView.setWebViewClient(new bw(this, (byte) 3));
                    HashSet hashSet = new HashSet();
                    hashSet.add(this.f);
                    m0g.a(webView, "TelegramWebProxy", hashSet, new nhf(this, (byte) 8));
                    webView.loadUrl(this.g);
                } catch (Exception e) {
                    ug4.g(e, true);
                    h();
                }
            }
        }
    }

    public final void g() {
        WebView webView = this.o;
        this.o = null;
        this.p = null;
        this.r = false;
        if (webView != null) {
            try {
                webView.stopLoading();
                webView.loadUrl("about:blank");
                webView.removeAllViews();
                webView.destroy();
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    public final void h() {
        synchronized (this.a) {
            if (!this.u && !this.v) {
                this.v = true;
                int i = 0;
                this.t = false;
                this.p = null;
                this.n.clear();
                this.w = 0;
                ArrayList arrayList = new ArrayList(this.m.values());
                this.m.clear();
                this.a.notifyAll();
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    try {
                        ((c0g) obj).b.close();
                    } catch (Exception unused) {
                    }
                }
                nm.h3(new a0g(this, (byte) 3));
            }
        }
    }

    public final void i(String str, g26 g26Var) {
        d0g d0gVar;
        if (str != null && str.length() <= 16384) {
            try {
                JSONObject c = j0i.c(str);
                String optString = c.optString("t");
                if ("tproxy-android-init".equals(optString) && c.optInt("v") == 1 && this.h.equals(c.optString("nonce"))) {
                    synchronized (this.a) {
                        if (!this.u && this.p == null) {
                            this.p = g26Var;
                            if (this.q) {
                                this.r = true;
                                n(16, 0, new byte[]{1});
                                return;
                            }
                            WebView webView = this.o;
                            def defVar = new def(this, webView, g26Var, (byte) 25);
                            nm.i3(defVar, 5000L);
                            try {
                                d0gVar = this;
                                try {
                                    webView.evaluateJavascript("(function(){\n'use strict';\ntry {\n var bridge=window.TelegramWebProxy;\n if(!bridge||typeof bridge.postMessage!=='function'||typeof bridge.onmessage!=='function')return false;\n var nativePost=bridge.postMessage;\n var receive=bridge.onmessage;\n var prefix='tproxy-base64:';\n var maxBytes=1048584;\n var maxChars=1398112;\n function post(value){\n  if(value instanceof ArrayBuffer){\n   if(value.byteLength>maxBytes)throw new Error('WEB proxy frame too large');\n   var bytes=new Uint8Array(value),parts=[];\n   for(var i=0;i<bytes.length;i+=8192){\n    parts.push(String.fromCharCode.apply(null,bytes.subarray(i,Math.min(i+8192,bytes.length))));\n   }\n   nativePost.call(bridge,prefix+btoa(parts.join('')));\n  }else nativePost.call(bridge,value);\n }\n function onmessage(event){\n  var data=event.data;\n  if(typeof data==='string'&&data.indexOf(prefix)===0){\n   try {\n    var encoded=data.substring(prefix.length);\n    if(encoded.length>maxChars)throw new Error('WEB proxy frame too large');\n    var binary=atob(encoded);\n    if(binary.length>maxBytes)throw new Error('WEB proxy frame too large');\n    var bytes=new Uint8Array(binary.length);\n    for(var i=0;i<binary.length;i++)bytes[i]=binary.charCodeAt(i);\n    receive.call(bridge,{data:bytes.buffer});\n   }catch(error){nativePost.call(bridge,'{\"t\":\"close\"}');}\n  }else receive.call(bridge,event);\n }\n bridge.postMessage=post;\n bridge.onmessage=onmessage;\n return bridge.postMessage===post&&bridge.onmessage===onmessage;\n}catch(error){return false;}\n})()\n", new yyf(d0gVar, defVar, webView, g26Var, (byte) 2));
                                } catch (Exception e) {
                                    e = e;
                                    Exception exc = e;
                                    nm.r(defVar);
                                    ug4.g(exc, true);
                                    ug4.d("WEB proxy: Base64 bridge installation threw an exception; transport stopped");
                                    d0gVar.q();
                                }
                            } catch (Exception e2) {
                                e = e2;
                                d0gVar = this;
                            }
                        }
                    }
                } else if ("close".equals(optString) || "failed".equals(c.optString("state"))) {
                    h();
                }
            } catch (Exception unused) {
            }
        }
    }

    public final boolean j(WebView webView) {
        String url = webView.getUrl();
        if (url != null) {
            Uri parse = Uri.parse(url);
            if ("https".equalsIgnoreCase(parse.getScheme()) && this.c.equalsIgnoreCase(parse.getHost()) && parse.getUserInfo() == null && parse.getPort() == -1 && this.d.equals(parse.getPath())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void m(byte[] r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d0g.m(byte[]):void");
    }

    public final void n(int i, int i2, byte[] bArr) {
        if (bArr == null) {
            bArr = new byte[0];
        }
        byte[] array = ByteBuffer.allocate(bArr.length + 8).put((byte) i).put((byte) (i2 >> 16)).put((byte) (i2 >> 8)).put((byte) i2).putInt(bArr.length).put(bArr).array();
        synchronized (this.a) {
            if (!this.u && this.n.size() < 8192 && this.w <= 67108864 - array.length) {
                this.n.add(array);
                this.w += array.length;
                nm.h3(new a0g(this, (byte) 4));
                return;
            }
            h();
        }
    }

    public final void q() {
        synchronized (this.a) {
            if (this.u) {
                return;
            }
            this.u = true;
            this.t = false;
            this.v = false;
            ArrayList arrayList = new ArrayList(this.m.values());
            this.m.clear();
            this.n.clear();
            this.w = 0;
            this.a.notifyAll();
            try {
                this.i.close();
            } catch (Exception unused) {
            }
            ft ftVar = ft.f;
            if (ftVar != null) {
                ftVar.d.remove(this);
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                try {
                    ((c0g) obj).b.close();
                } catch (Exception unused2) {
                }
            }
            nm.h3(new a0g(this, (byte) 0));
            this.j.shutdownNow();
            this.k.shutdownNow();
        }
    }

    @Override
    public final void a() {
    }
}
