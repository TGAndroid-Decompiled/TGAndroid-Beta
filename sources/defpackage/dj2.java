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
public final class dj2 extends qo7 {
    public static final fj2 l;
    public static final HashMap m;
    public final ExtendedDefaultDataSourceFactory e;
    public final l32 f;
    public final wgf g;
    public final HashMap h;
    public Pair i;
    public boolean j;
    public final AtomicInteger k;

    static {
        fj2 fj2Var = new fj2(new ej2("image/png", Uri.parse("file:///android_asset/cast/default.png"), "/assets/default"));
        l = fj2Var;
        fj2[] fj2VarArr = {fj2Var};
        HashMap hashMap = new HashMap();
        m = hashMap;
        fj2 fj2Var2 = fj2VarArr[0];
        hashMap.put(fj2Var2.d, fj2Var2);
    }

    public dj2() {
        this.c = new pi2((byte) 4);
        this.h = new HashMap();
        this.i = null;
        this.j = false;
        this.k = new AtomicInteger();
        this.f = new l32((byte) 13);
        this.g = new wgf((byte) 19);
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
                ve4.g(e, true);
            }
        }
        return (String.valueOf(ipAddress & 255) + '.' + ((ipAddress >> 8) & 255) + '.' + ((ipAddress >> 16) & 255) + '.' + ((ipAddress >> 24) & 255)).concat(":61578");
    }

    public static String i(String str, String str2) {
        return en4.x("http://", str, str2);
    }

    @Override
    public final oo7 d(mo7 mo7Var) {
        String str;
        int incrementAndGet = this.k.incrementAndGet();
        StringBuilder l2 = ep9.l(incrementAndGet, "Request ", " ");
        switch (mo7Var.g) {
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
        l2.append(str);
        l2.append(" ");
        l2.append(mo7Var.f);
        l2.append(" ");
        l2.append((String) mo7Var.i.get("range"));
        Log.d("CAST_SERVER", l2.toString());
        try {
            oo7 j = j(mo7Var);
            h02 h02Var = j.e;
            h02Var.put("Access-Control-Allow-Origin", "*");
            h02Var.put("Access-Control-Max-Age", "3628800");
            h02Var.put("Access-Control-Allow-Methods", "*");
            h02Var.put("Access-Control-Allow-Headers", "*");
            return j;
        } catch (Throwable unused) {
            Log.d("CAST_SERVER", "Error " + incrementAndGet);
            oo7 b = qo7.b(29, "text/plain", "Error reading file");
            h02 h02Var2 = b.e;
            h02Var2.put("Access-Control-Allow-Origin", "*");
            h02Var2.put("Access-Control-Max-Age", "3628800");
            h02Var2.put("Access-Control-Allow-Methods", "*");
            h02Var2.put("Access-Control-Allow-Headers", "*");
            return b;
        }
    }

    public final void g() {
        boolean isEmpty = this.h.isEmpty();
        boolean z = this.j;
        if (isEmpty) {
            if (z) {
                try {
                    qo7.c(this.a);
                    ArrayList arrayList = new ArrayList((List) this.c.c);
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        jo7 jo7Var = (jo7) obj;
                        qo7.c(jo7Var.a);
                        qo7.c(jo7Var.b);
                    }
                    Thread thread = this.b;
                    if (thread != null) {
                        thread.join();
                    }
                } catch (Exception e) {
                    qo7.d.log(Level.SEVERE, "Could not stop all connections", (Throwable) e);
                }
                this.j = false;
            }
        } else if (!z) {
            try {
                e();
                this.j = true;
            } catch (IOException e2) {
                knb.h(e2);
            }
        }
    }

    public final defpackage.oo7 j(defpackage.mo7 r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dj2.j(mo7):oo7");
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
