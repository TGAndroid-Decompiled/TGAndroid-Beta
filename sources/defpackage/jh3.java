package defpackage;

import android.net.TrafficStats;
import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
public final class jh3 extends mi0 {
    public final boolean a;
    public final int b;
    public final int c;
    public final String d;
    public final ct4 e;
    public final ct4 f;
    public sc3 h;
    public HttpURLConnection n;
    public InputStream r;
    public boolean s;
    public int w;
    public long x;
    public long y;

    public jh3(String str, int i, int i2, boolean z, ct4 ct4Var) {
        super(true);
        this.d = str;
        this.b = i;
        this.c = i2;
        this.a = z;
        this.e = ct4Var;
        this.f = new ct4((byte) 5);
    }

    public final void a() {
        HttpURLConnection httpURLConnection = this.n;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                j3e.e("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
        }
    }

    public final URL b(URL url, String str) {
        if (str != null) {
            try {
                URL url2 = new URL(url, str);
                String protocol = url2.getProtocol();
                if (!"https".equals(protocol) && !"http".equals(protocol)) {
                    throw new wu5(y50.i("Unsupported protocol redirect: ", protocol), 2001);
                }
                if (!this.a && !protocol.equals(url.getProtocol())) {
                    String protocol2 = url.getProtocol();
                    throw new wu5("Disallowed cross-protocol redirect (" + protocol2 + " to " + protocol + ")", 2001);
                }
                return url2;
            } catch (MalformedURLException e) {
                throw new wu5(e, 2001, 1);
            }
        }
        throw new wu5("Null location redirect", 2001);
    }

    public final HttpURLConnection c(sc3 sc3Var) {
        boolean z;
        HttpURLConnection d;
        URL url = new URL(sc3Var.a.toString());
        byte b = sc3Var.b;
        byte[] bArr = sc3Var.c;
        long j = sc3Var.e;
        long j2 = sc3Var.f;
        byte b2 = 1;
        int i = 0;
        if ((sc3Var.h & 1) == 1) {
            z = true;
        } else {
            z = false;
        }
        if (!this.a) {
            return d(url, b, bArr, j, j2, z, true, sc3Var.d);
        }
        while (true) {
            int i2 = i + 1;
            if (i <= 20) {
                d = d(url, b, bArr, j, j2, z, false, sc3Var.d);
                int responseCode = d.getResponseCode();
                String headerField = d.getHeaderField("Location");
                if ((b != b2 && b != 3) || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303 && responseCode != 307 && responseCode != 308)) {
                    if (b != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                        break;
                    }
                    d.disconnect();
                    url = b(url, headerField);
                    bArr = null;
                    b = 1;
                } else {
                    d.disconnect();
                    url = b(url, headerField);
                }
                i = i2;
                b2 = 1;
            } else {
                throw new wu5(new NoRouteToHostException(dg9.m(i2, "Too many redirects: ")), 2001, 1);
            }
        }
        return d;
    }

    @Override
    public final void close() {
        try {
            InputStream inputStream = this.r;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    String str = ayc.a;
                    throw new wu5(e, 2000, 3);
                }
            }
        } finally {
            this.r = null;
            a();
            if (this.s) {
                this.s = false;
                transferEnded();
            }
            this.n = null;
            this.h = null;
            TrafficStats.clearThreadStatsTag();
        }
    }

    public final HttpURLConnection d(URL url, int i, byte[] bArr, long j, long j2, boolean z, boolean z2, Map map) {
        String sb;
        String str;
        boolean z3;
        String str2;
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.b);
        httpURLConnection.setReadTimeout(this.c);
        HashMap hashMap = new HashMap();
        hashMap.putAll(this.e.d0());
        hashMap.putAll(this.f.d0());
        hashMap.putAll(map);
        for (Map.Entry entry : hashMap.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        Pattern pattern = bv5.a;
        if (j == 0 && j2 == -1) {
            sb = null;
        } else {
            StringBuilder o = j19.o(j, "bytes=", "-");
            if (j2 != -1) {
                o.append((j + j2) - 1);
            }
            sb = o.toString();
        }
        if (sb != null) {
            httpURLConnection.setRequestProperty("Range", sb);
        }
        String str3 = this.d;
        if (str3 != null) {
            httpURLConnection.setRequestProperty("User-Agent", str3);
        }
        if (z) {
            str = "gzip";
        } else {
            str = "identity";
        }
        httpURLConnection.setRequestProperty("Accept-Encoding", str);
        httpURLConnection.setInstanceFollowRedirects(z2);
        if (bArr != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        httpURLConnection.setDoOutput(z3);
        int i2 = sc3.i;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    str2 = "HEAD";
                } else {
                    w5c.e();
                    return null;
                }
            } else {
                str2 = "POST";
            }
        } else {
            str2 = "GET";
        }
        httpURLConnection.setRequestMethod(str2);
        if (bArr != null) {
            httpURLConnection.setFixedLengthStreamingMode(bArr.length);
            httpURLConnection.connect();
            OutputStream outputStream = httpURLConnection.getOutputStream();
            outputStream.write(bArr);
            outputStream.close();
            return httpURLConnection;
        }
        httpURLConnection.connect();
        return httpURLConnection;
    }

    public final void g(long j) {
        if (j != 0) {
            byte[] bArr = new byte[4096];
            while (j > 0) {
                InputStream inputStream = this.r;
                String str = ayc.a;
                int read = inputStream.read(bArr, 0, (int) Math.min(j, 4096L));
                if (!Thread.currentThread().isInterrupted()) {
                    if (read != -1) {
                        j -= read;
                        bytesTransferred(read);
                    } else {
                        throw new wu5();
                    }
                } else {
                    throw new wu5(new InterruptedIOException(), 2000, 1);
                }
            }
        }
    }

    @Override
    public final Map getResponseHeaders() {
        HttpURLConnection httpURLConnection = this.n;
        if (httpURLConnection == null) {
            return er9.h;
        }
        return new ih3(httpURLConnection.getHeaderFields());
    }

    @Override
    public final Uri getUri() {
        HttpURLConnection httpURLConnection = this.n;
        if (httpURLConnection != null) {
            return Uri.parse(httpURLConnection.getURL().toString());
        }
        sc3 sc3Var = this.h;
        if (sc3Var != null) {
            return sc3Var.a;
        }
        return null;
    }

    @Override
    public final long open(defpackage.sc3 r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jh3.open(sc3):long");
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        try {
            long j = this.x;
            if (j != -1) {
                long j2 = j - this.y;
                if (j2 != 0) {
                    i2 = (int) Math.min(i2, j2);
                }
                return -1;
            }
            InputStream inputStream = this.r;
            String str = ayc.a;
            int read = inputStream.read(bArr, i, i2);
            if (read != -1) {
                this.y += read;
                bytesTransferred(read);
                return read;
            }
            return -1;
        } catch (IOException e) {
            String str2 = ayc.a;
            throw wu5.a(e, 2);
        }
    }
}
