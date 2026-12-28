package defpackage;

import android.net.Uri;
import android.net.wifi.WifiManager;
import android.util.Log;
import android.util.Pair;
import java.io.File;
import java.io.IOException;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Level;
import org.telegram.messenger.a;
import org.telegram.messenger.secretmedia.ExtendedDefaultDataSourceFactory;
public final class hj2 extends jr7 {
    public static final jj2 l;
    public static final HashMap m;
    public final ExtendedDefaultDataSourceFactory e;
    public final zx1 f;
    public final egi g;
    public final HashMap h;
    public Pair i;
    public boolean j;
    public final AtomicInteger k;

    static {
        jj2 jj2Var = new jj2(new ij2("image/png", Uri.parse("file:///android_asset/cast/default.png"), "/assets/default"));
        l = jj2Var;
        jj2[] jj2VarArr = {jj2Var};
        HashMap hashMap = new HashMap();
        m = hashMap;
        jj2 jj2Var2 = jj2VarArr[0];
        hashMap.put(jj2Var2.d, jj2Var2);
    }

    public hj2() {
        this.c = new ti2((byte) 5);
        this.h = new HashMap();
        this.i = null;
        this.j = false;
        this.k = new AtomicInteger();
        this.f = new zx1((byte) 16);
        this.g = new egi((byte) 20);
        this.e = new ExtendedDefaultDataSourceFactory(a.b, "Mozilla/5.0 (X11; Linux x86_64; rv:10.0) Gecko/20150101 Firefox/47.0 (Chrome)");
    }

    public static String h() {
        int ipAddress = ((WifiManager) a.b.getSystemService("wifi")).getConnectionInfo().getIpAddress();
        if (ipAddress == 0) {
            try {
                Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
                while (networkInterfaces.hasMoreElements()) {
                    Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                    while (inetAddresses.hasMoreElements()) {
                        InetAddress nextElement = inetAddresses.nextElement();
                        if (nextElement.isSiteLocalAddress()) {
                            byte[] address = nextElement.getAddress();
                            ipAddress = ((address[0] + 256) % 256) + (((address[1] + 256) % 256) << 8) + (((address[2] + 256) % 256) << 16) + (((address[3] + 256) % 256) << 24);
                        }
                    }
                }
            } catch (SocketException e) {
                tg4.g(e, true);
            }
        }
        return (String.valueOf(ipAddress & 255) + '.' + ((ipAddress >> 8) & 255) + '.' + ((ipAddress >> 16) & 255) + '.' + ((ipAddress >> 24) & 255)).concat(":61578");
    }

    public static String i(String str, String str2) {
        return ss6.o("http://", str, str2);
    }

    @Override
    public final hr7 d(t02 t02Var) {
        String str;
        int incrementAndGet = this.k.incrementAndGet();
        StringBuilder m2 = emb.m(incrementAndGet, "Request ", " ");
        switch (t02Var.c) {
            case 1:
                str = "GET";
                break;
            case 2:
                str = "PUT";
                break;
            case 3:
                str = "POST";
                break;
            case 4:
                str = "DELETE";
                break;
            case 5:
                str = "HEAD";
                break;
            case 6:
                str = "OPTIONS";
                break;
            case 7:
                str = "TRACE";
                break;
            case 8:
                str = "CONNECT";
                break;
            case 9:
                str = "PATCH";
                break;
            case 10:
                str = "PROPFIND";
                break;
            case 11:
                str = "PROPPATCH";
                break;
            case 12:
                str = "MKCOL";
                break;
            case 13:
                str = "MOVE";
                break;
            case 14:
                str = "COPY";
                break;
            case 15:
                str = "LOCK";
                break;
            case 16:
                str = "UNLOCK";
                break;
            default:
                str = "null";
                break;
        }
        m2.append(str);
        m2.append(" ");
        m2.append((String) t02Var.g);
        m2.append(" ");
        m2.append((String) ((HashMap) t02Var.i).get("range"));
        Log.d("CAST_SERVER", m2.toString());
        try {
            hr7 j = j(t02Var);
            j02 j02Var = j.e;
            j02Var.put("Access-Control-Allow-Origin", "*");
            j02Var.put("Access-Control-Max-Age", "3628800");
            j02Var.put("Access-Control-Allow-Methods", "*");
            j02Var.put("Access-Control-Allow-Headers", "*");
            return j;
        } catch (Throwable unused) {
            Log.d("CAST_SERVER", "Error " + incrementAndGet);
            hr7 b = jr7.b(29, "text/plain", "Error reading file");
            j02 j02Var2 = b.e;
            j02Var2.put("Access-Control-Allow-Origin", "*");
            j02Var2.put("Access-Control-Max-Age", "3628800");
            j02Var2.put("Access-Control-Allow-Methods", "*");
            j02Var2.put("Access-Control-Allow-Headers", "*");
            return b;
        }
    }

    public final void g() {
        boolean isEmpty = this.h.isEmpty();
        boolean z = this.j;
        if (isEmpty) {
            if (z) {
                try {
                    jr7.c(this.a);
                    ArrayList arrayList = new ArrayList((List) this.c.c);
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        dr7 dr7Var = (dr7) obj;
                        jr7.c(dr7Var.a);
                        jr7.c(dr7Var.b);
                    }
                    Thread thread = this.b;
                    if (thread != null) {
                        thread.join();
                    }
                } catch (Exception e) {
                    jr7.d.log(Level.SEVERE, "Could not stop all connections", (Throwable) e);
                }
                this.j = false;
            }
        } else if (!z) {
            try {
                e();
                this.j = true;
            } catch (IOException e2) {
                wte.l(e2);
            }
        }
    }

    public final defpackage.hr7 j(defpackage.t02 r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hj2.j(t02):hr7");
    }

    public final void k(File file, String str) {
        if (str != null && file != null) {
            this.i = new Pair(str, file);
        } else {
            Pair pair = this.i;
            if (pair != null && ((File) pair.second).exists()) {
                try {
                    ((File) this.i.second).delete();
                } catch (Exception unused) {
                }
            }
            this.i = null;
        }
        g();
    }
}
