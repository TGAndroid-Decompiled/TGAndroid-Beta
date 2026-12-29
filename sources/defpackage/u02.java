package defpackage;

import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.StringTokenizer;
import java.util.logging.Level;
import javax.net.ssl.SSLException;
import org.telegram.ui.ActionBar.e;
public final class u02 {
    public int a;
    public int b;
    public int c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;
    public Object k;
    public Object l;
    public Object m;

    public u02(os7 os7Var, ze4 ze4Var, InputStream inputStream, OutputStream outputStream, InetAddress inetAddress) {
        String str;
        this.m = os7Var;
        this.d = ze4Var;
        this.f = new BufferedInputStream(inputStream, 8192);
        this.e = outputStream;
        if (!inetAddress.isLoopbackAddress() && !inetAddress.isAnyLocalAddress()) {
            str = inetAddress.getHostAddress().toString();
        } else {
            str = "127.0.0.1";
        }
        this.k = str;
        if (!inetAddress.isLoopbackAddress() && !inetAddress.isAnyLocalAddress()) {
            inetAddress.getHostName().getClass();
        }
        this.i = new HashMap();
    }

    public static void c(String str, HashMap hashMap) {
        String trim;
        String str2;
        StringTokenizer stringTokenizer = new StringTokenizer(str, "&");
        while (stringTokenizer.hasMoreTokens()) {
            String nextToken = stringTokenizer.nextToken();
            int indexOf = nextToken.indexOf(61);
            if (indexOf >= 0) {
                trim = os7.a(nextToken.substring(0, indexOf)).trim();
                str2 = os7.a(nextToken.substring(indexOf + 1));
            } else {
                trim = os7.a(nextToken).trim();
                str2 = "";
            }
            List list = (List) hashMap.get(trim);
            if (list == null) {
                list = new ArrayList();
                hashMap.put(trim, list);
            }
            list.add(str2);
        }
    }

    public static int e(int i, byte[] bArr) {
        int i2;
        int i3 = 0;
        while (true) {
            int i4 = i3 + 1;
            if (i4 >= i) {
                return 0;
            }
            byte b = bArr[i3];
            if (b == 13 && bArr[i4] == 10 && (i2 = i3 + 3) < i && bArr[i3 + 2] == 13 && bArr[i2] == 10) {
                return i3 + 4;
            }
            if (b == 10 && bArr[i4] == 10) {
                return i3 + 2;
            }
            i3 = i4;
        }
    }

    public final void a(boolean z, boolean z2) {
        boolean z3;
        e eVar = (e) this.d;
        bxb bxbVar = (bxb) this.e;
        if (((FrameLayout) this.f).getVisibility() == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z != z3) {
            if (z) {
                int i = this.c;
                if (i == -1 && bxbVar != null) {
                    mk7 messagesController = eVar.getMessagesController();
                    long j = bxbVar.id;
                    i = messagesController.d4.getInt("chatPendingRequests" + j, 0);
                    this.c = i;
                }
                if (this.b != i) {
                    if (i != 0 && bxbVar != null) {
                        eVar.getMessagesController().W4(0, bxbVar.id);
                    }
                } else {
                    return;
                }
            }
            t02 t02Var = (t02) this.m;
            if (t02Var != null) {
                t02Var.c(z, z2);
            }
        }
    }

    public final void b(BufferedReader bufferedReader, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        String a;
        try {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                return;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(readLine);
            if (stringTokenizer.hasMoreTokens()) {
                hashMap.put("method", stringTokenizer.nextToken());
                if (stringTokenizer.hasMoreTokens()) {
                    String nextToken = stringTokenizer.nextToken();
                    int indexOf = nextToken.indexOf(63);
                    if (indexOf >= 0) {
                        c(nextToken.substring(indexOf + 1), hashMap2);
                        a = os7.a(nextToken.substring(0, indexOf));
                    } else {
                        a = os7.a(nextToken);
                    }
                    if (stringTokenizer.hasMoreTokens()) {
                        this.l = stringTokenizer.nextToken();
                    } else {
                        this.l = "HTTP/1.1";
                        os7.d.log(Level.FINE, "no protocol version specified, strange. Assuming HTTP/1.1.");
                    }
                    String readLine2 = bufferedReader.readLine();
                    while (readLine2 != null && !readLine2.trim().isEmpty()) {
                        int indexOf2 = readLine2.indexOf(58);
                        if (indexOf2 >= 0) {
                            hashMap3.put(readLine2.substring(0, indexOf2).trim().toLowerCase(Locale.US), readLine2.substring(indexOf2 + 1).trim());
                        }
                        readLine2 = bufferedReader.readLine();
                    }
                    hashMap.put("uri", a);
                    return;
                }
                throw new ns7("BAD REQUEST: Missing URI. Usage: GET /example/file.html");
            }
            throw new ns7("BAD REQUEST: Syntax error. Usage: GET /example/file.html");
        } catch (IOException e) {
            String message = e.getMessage();
            throw new ns7("SERVER INTERNAL ERROR: IOException: " + message, e);
        }
    }

    public final void d() {
        boolean z;
        String str = (String) this.k;
        os7 os7Var = (os7) this.m;
        ze4 ze4Var = (ze4) this.d;
        BufferedInputStream bufferedInputStream = (BufferedInputStream) this.f;
        OutputStream outputStream = (OutputStream) this.e;
        try {
            try {
                try {
                    try {
                        try {
                            byte[] bArr = new byte[8192];
                            boolean z2 = false;
                            this.a = 0;
                            this.b = 0;
                            bufferedInputStream.mark(8192);
                            try {
                                int read = bufferedInputStream.read(bArr, 0, 8192);
                                if (read != -1) {
                                    while (read > 0) {
                                        int i = this.b + read;
                                        this.b = i;
                                        int e = e(i, bArr);
                                        this.a = e;
                                        if (e > 0) {
                                            break;
                                        }
                                        int i2 = this.b;
                                        read = bufferedInputStream.read(bArr, i2, 8192 - i2);
                                    }
                                    if (this.a < this.b) {
                                        bufferedInputStream.reset();
                                        bufferedInputStream.skip(this.a);
                                    }
                                    this.h = new HashMap();
                                    ((HashMap) this.i).clear();
                                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr, 0, this.b)));
                                    HashMap hashMap = new HashMap();
                                    b(bufferedReader, hashMap, (HashMap) this.h, (HashMap) this.i);
                                    if (str != null) {
                                        ((HashMap) this.i).put("remote-addr", str);
                                        ((HashMap) this.i).put("http-client-ip", str);
                                    }
                                    int b = zt6.b((String) hashMap.get("method"));
                                    this.c = b;
                                    if (b != 0) {
                                        this.g = (String) hashMap.get("uri");
                                        this.j = new ks7((HashMap) this.i);
                                        String str2 = (String) ((HashMap) this.i).get("connection");
                                        if ("HTTP/1.1".equals((String) this.l) && (str2 == null || !str2.matches("(?i).*close.*"))) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        ms7 d = os7Var.d(this);
                                        String str3 = (String) ((HashMap) this.i).get("accept-encoding");
                                        ((ks7) this.j).c();
                                        d.h = this.c;
                                        if (os7.f(d) && str3 != null && str3.contains("gzip")) {
                                            z2 = true;
                                        }
                                        d.r = z2;
                                        d.s = z;
                                        d.e(outputStream);
                                        if (z && !d.b()) {
                                            os7.c(d);
                                            ze4Var.a();
                                            return;
                                        }
                                        throw new SocketException("NanoHttpd Shutdown");
                                    }
                                    throw new ns7("BAD REQUEST: Syntax error. HTTP verb " + ((String) hashMap.get("method")) + " unhandled.");
                                }
                                os7.c(bufferedInputStream);
                                os7.c(outputStream);
                                throw new SocketException("NanoHttpd Shutdown");
                            } catch (SSLException e2) {
                                throw e2;
                            } catch (IOException unused) {
                                os7.c(bufferedInputStream);
                                os7.c(outputStream);
                                throw new SocketException("NanoHttpd Shutdown");
                            }
                        } catch (ns7 e3) {
                            os7.b(e3.a, "text/plain", e3.getMessage()).e(outputStream);
                            os7.c(outputStream);
                        }
                    } catch (SocketTimeoutException e4) {
                        throw e4;
                    }
                } catch (SocketException e5) {
                    throw e5;
                }
            } catch (SSLException e6) {
                os7.b(29, "text/plain", "SSL PROTOCOL FAILURE: " + e6.getMessage()).e(outputStream);
                os7.c(outputStream);
            } catch (IOException e7) {
                os7.b(29, "text/plain", "SERVER INTERNAL ERROR: IOException: " + e7.getMessage()).e(outputStream);
                os7.c(outputStream);
            }
        } finally {
            os7.c(null);
            ze4Var.a();
        }
    }

    public final FrameLayout f() {
        e eVar = (e) this.d;
        if (((FrameLayout) this.f) == null) {
            FrameLayout frameLayout = new FrameLayout(eVar.getParentActivity());
            this.f = frameLayout;
            frameLayout.setBackground(yle.L0(false));
            ((FrameLayout) this.f).setOnClickListener(new View.OnClickListener(this) {
                public final u02 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    u02 u02Var = this.b;
                    switch (b) {
                        case 0:
                            e eVar2 = (e) u02Var.d;
                            s02 s02Var = (s02) u02Var.k;
                            if (s02Var == null) {
                                s02Var = new s02(u02Var, eVar2, ((bxb) u02Var.e).id);
                                u02Var.k = s02Var;
                            }
                            eVar2.showDialog(s02Var);
                            return;
                        default:
                            ((e) u02Var.d).getMessagesController().W4(u02Var.b, ((bxb) u02Var.e).id);
                            u02Var.c = u02Var.b;
                            u02Var.a(false, true);
                            return;
                    }
                }
            });
            LinearLayout linearLayout = new LinearLayout(eVar.getParentActivity());
            this.h = linearLayout;
            linearLayout.setOrientation(0);
            ((FrameLayout) this.f).addView((LinearLayout) this.h, euh.d(-1, -1.0f, 48, 0.0f, 0.0f, 100.0f, 0.0f));
            r02 r02Var = new r02((byte) 0, eVar.getParentActivity(), false);
            this.g = r02Var;
            r02Var.setAvatarsTextSize(nm.M(18.0f));
            he0 he0Var = ((r02) this.g).a;
            for (int i = 0; i < he0Var.c.length; i++) {
                he0Var.j(0, 0, null);
            }
            ((LinearLayout) this.h).addView((r02) this.g, euh.d(-2, -1.0f, 48, 8.0f, 0.0f, 10.0f, 0.0f));
            TextView textView = new TextView(eVar.getParentActivity());
            this.i = textView;
            textView.setEllipsize(TextUtils.TruncateAt.END);
            ((TextView) this.i).setGravity(16);
            ((TextView) this.i).setSingleLine();
            ((TextView) this.i).setText((CharSequence) null);
            ane.X((TextView) this.i, yle.Qe, eVar.getResourceProvider());
            ((TextView) this.i).setTypeface(nm.o());
            ((LinearLayout) this.h).addView((TextView) this.i, euh.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
            this.j = new ImageView(eVar.getParentActivity());
            int i2 = yle.r7;
            int themedColor = eVar.getThemedColor(i2);
            qw9 d0 = yle.d0(436207615 & themedColor, 1, nm.M(14.0f));
            int i3 = themedColor >>> 24;
            ImageView imageView = (ImageView) this.j;
            if (i3 == 255) {
                ane.R(imageView, d0, null, ane.g(i2, 25), eVar.getResourceProvider());
            } else {
                imageView.setBackground(d0);
            }
            ane.s((ImageView) this.j, yle.Oe, eVar.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            ((ImageView) this.j).setContentDescription(fj6.M0(2131751964, null));
            ((ImageView) this.j).setImageResource(2131231997);
            ((ImageView) this.j).setScaleType(ImageView.ScaleType.CENTER);
            ((ImageView) this.j).setOnClickListener(new View.OnClickListener(this) {
                public final u02 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    u02 u02Var = this.b;
                    switch (b) {
                        case 0:
                            e eVar2 = (e) u02Var.d;
                            s02 s02Var = (s02) u02Var.k;
                            if (s02Var == null) {
                                s02Var = new s02(u02Var, eVar2, ((bxb) u02Var.e).id);
                                u02Var.k = s02Var;
                            }
                            eVar2.showDialog(s02Var);
                            return;
                        default:
                            ((e) u02Var.d).getMessagesController().W4(u02Var.b, ((bxb) u02Var.e).id);
                            u02Var.c = u02Var.b;
                            u02Var.a(false, true);
                            return;
                    }
                }
            });
            ((FrameLayout) this.f).addView((ImageView) this.j, euh.d(36, -1.0f, 53, 0.0f, 0.0f, 4.0f, 0.0f));
            dxb dxbVar = (dxb) this.l;
            if (dxbVar != null) {
                g(dxbVar.requests_pending, dxbVar.recent_requesters, false);
            }
        }
        return (FrameLayout) this.f;
    }

    public final void g(int i, List list, boolean z) {
        e eVar = (e) this.d;
        bxb bxbVar = (bxb) this.e;
        if (((FrameLayout) this.f) != null) {
            if (i <= 0) {
                if (bxbVar != null) {
                    eVar.getMessagesController().W4(0, bxbVar.id);
                    this.c = 0;
                }
                a(false, z);
                this.b = 0;
            } else if (this.b != i) {
                this.b = i;
                ((TextView) this.i).setText(fj6.G(i, "JoinUsersRequests", new Object[0]));
                a(true, z);
                if (list != null && !list.isEmpty()) {
                    int min = Math.min(3, list.size());
                    for (int i2 = 0; i2 < min; i2++) {
                        k2d b2 = eVar.getMessagesController().b2((Long) list.get(i2));
                        if (b2 != null) {
                            ((r02) this.g).b(i2, this.a, b2);
                        }
                    }
                    ((r02) this.g).setCount(min);
                    ((r02) this.g).a(true);
                }
            }
        }
    }

    public u02(e eVar, bxb bxbVar) {
        this.c = -1;
        this.d = eVar;
        this.e = bxbVar;
        this.a = eVar.getCurrentAccount();
    }
}
