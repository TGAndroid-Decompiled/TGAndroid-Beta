package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class pb5 {
    public final int a;
    public final String b;
    public final c c;
    public boolean d;
    public boolean e;
    public String f;
    public int g;
    public int h;
    public int j;
    public e0g k;
    public long l;
    public int i = -1;
    public final lb5 m = new Runnable(this) {
        public final pb5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            pb5 pb5Var = this.b;
            switch (b) {
                case 0:
                    pb5Var.e();
                    return;
                case 1:
                    if (pb5Var.d) {
                        pb5Var.d("URL expired; renewing connection");
                        pb5Var.a();
                        pb5Var.e();
                        return;
                    }
                    return;
                default:
                    pb5Var.f("connection or subscription timed out");
                    return;
            }
        }
    };
    public final lb5 n = new Runnable(this) {
        public final pb5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            pb5 pb5Var = this.b;
            switch (b) {
                case 0:
                    pb5Var.e();
                    return;
                case 1:
                    if (pb5Var.d) {
                        pb5Var.d("URL expired; renewing connection");
                        pb5Var.a();
                        pb5Var.e();
                        return;
                    }
                    return;
                default:
                    pb5Var.f("connection or subscription timed out");
                    return;
            }
        }
    };
    public final lb5 o = new Runnable(this) {
        public final pb5 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            pb5 pb5Var = this.b;
            switch (b) {
                case 0:
                    pb5Var.e();
                    return;
                case 1:
                    if (pb5Var.d) {
                        pb5Var.d("URL expired; renewing connection");
                        pb5Var.a();
                        pb5Var.e();
                        return;
                    }
                    return;
                default:
                    pb5Var.f("connection or subscription timed out");
                    return;
            }
        }
    };
    public final ru3 p = new ru3(this, (byte) 13);

    public pb5(int i, String str, c cVar) {
        this.a = i;
        this.b = str;
        this.c = cVar;
    }

    public static String b(f0g f0gVar) {
        String str;
        ep5 ep5Var;
        switch (f0gVar.a) {
            case 1:
                str = "NOT_IN_CREATED_STATE";
                break;
            case 2:
                str = "SOCKET_INPUT_STREAM_FAILURE";
                break;
            case 3:
                str = "SOCKET_OUTPUT_STREAM_FAILURE";
                break;
            case 4:
                str = "OPENING_HAHDSHAKE_REQUEST_FAILURE";
                break;
            case 5:
                str = "OPENING_HANDSHAKE_RESPONSE_FAILURE";
                break;
            case 6:
                str = "STATUS_LINE_EMPTY";
                break;
            case 7:
                str = "STATUS_LINE_BAD_FORMAT";
                break;
            case 8:
                str = "NOT_SWITCHING_PROTOCOLS";
                break;
            case 9:
                str = "HTTP_HEADER_FAILURE";
                break;
            case 10:
                str = "NO_UPGRADE_HEADER";
                break;
            case 11:
                str = "NO_WEBSOCKET_IN_UPGRADE_HEADER";
                break;
            case 12:
                str = "NO_CONNECTION_HEADER";
                break;
            case 13:
                str = "NO_UPGRADE_IN_CONNECTION_HEADER";
                break;
            case 14:
                str = "NO_SEC_WEBSOCKET_ACCEPT_HEADER";
                break;
            case 15:
                str = "UNEXPECTED_SEC_WEBSOCKET_ACCEPT_HEADER";
                break;
            case 16:
                str = "EXTENSION_PARSE_ERROR";
                break;
            case 17:
                str = "UNSUPPORTED_EXTENSION";
                break;
            case 18:
                str = "EXTENSIONS_CONFLICT";
                break;
            case 19:
                str = "UNSUPPORTED_PROTOCOL";
                break;
            case 20:
                str = "INSUFFICENT_DATA";
                break;
            case 21:
                str = "INVALID_PAYLOAD_LENGTH";
                break;
            case 22:
                str = "TOO_LONG_PAYLOAD";
                break;
            case 23:
                str = "INSUFFICIENT_MEMORY_FOR_PAYLOAD";
                break;
            case 24:
                str = "INTERRUPTED_IN_READING";
                break;
            case 25:
                str = "IO_ERROR_IN_READING";
                break;
            case 26:
                str = "IO_ERROR_IN_WRITING";
                break;
            case 27:
                str = "FLUSH_ERROR";
                break;
            case 28:
                str = "NON_ZERO_RESERVED_BITS";
                break;
            case 29:
                str = "UNEXPECTED_RESERVED_BIT";
                break;
            case 30:
                str = "FRAME_MASKED";
                break;
            case 31:
                str = "UNKNOWN_OPCODE";
                break;
            case 32:
                str = "FRAGMENTED_CONTROL_FRAME";
                break;
            case 33:
                str = "UNEXPECTED_CONTINUATION_FRAME";
                break;
            case 34:
                str = "CONTINUATION_NOT_CLOSED";
                break;
            case 35:
                str = "TOO_LONG_CONTROL_FRAME_PAYLOAD";
                break;
            case 36:
                str = "MESSAGE_CONSTRUCTION_ERROR";
                break;
            case 37:
                str = "TEXT_MESSAGE_CONSTRUCTION_ERROR";
                break;
            case 38:
                str = "UNEXPECTED_ERROR_IN_READING_THREAD";
                break;
            case 39:
                str = "UNEXPECTED_ERROR_IN_WRITING_THREAD";
                break;
            case 40:
                str = "PERMESSAGE_DEFLATE_UNSUPPORTED_PARAMETER";
                break;
            case 41:
                str = "PERMESSAGE_DEFLATE_INVALID_MAX_WINDOW_BITS";
                break;
            case 42:
                str = "COMPRESSION_ERROR";
                break;
            case 43:
                str = "DECOMPRESSION_ERROR";
                break;
            case 44:
                str = "SOCKET_CONNECT_ERROR";
                break;
            case 45:
                str = "PROXY_HANDSHAKE_ERROR";
                break;
            case 46:
                str = "SOCKET_OVERLAY_ERROR";
                break;
            case 47:
                str = "SSL_HANDSHAKE_ERROR";
                break;
            case 48:
                str = "NO_MORE_FRAME";
                break;
            case 49:
                str = "HOSTNAME_UNVERIFIED";
                break;
            default:
                str = "null";
                break;
        }
        if ((f0gVar instanceof f48) && (ep5Var = ((f48) f0gVar).b) != null) {
            StringBuilder l = h50.l(str, ", HTTP ");
            l.append(ep5Var.b);
            return l.toString();
        }
        return str;
    }

    public final void a() {
        boolean z;
        StringBuilder sb = new StringBuilder("disconnecting; socket=");
        if (this.k != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", subscribed=");
        sb.append(this.e);
        sb.append(", URL request=");
        sb.append(this.i);
        d(sb.toString());
        this.h++;
        this.e = false;
        nm.r(this.m);
        nm.r(this.n);
        nm.r(this.o);
        nm.r(this.p);
        if (this.i >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.i, true);
            this.i = -1;
        }
        e0g e0gVar = this.k;
        this.k = null;
        if (e0gVar != null) {
            e0gVar.c();
        }
    }

    public final boolean c(e0g e0gVar, int i) {
        if (this.d && this.k == e0gVar && this.h == i) {
            return true;
        }
        return false;
    }

    public final void d(String str) {
        ug4.b("[gram-wallet-streaming] account=" + this.a + " generation=" + this.h + " " + str);
    }

    public final void e() {
        if (!this.d) {
            return;
        }
        nm.r(this.m);
        final int i = this.h + 1;
        this.h = i;
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        d("requesting streaming URL; retry=" + this.j);
        nm.i3(this.o, 30000L);
        this.i = ConnectionsManager.getInstance(this.a).sendRequestTyped(new r0e((byte) 9), new lc((byte) 0), new nbf() {
            @Override
            public final void a(Object obj, Object obj2) {
                Object valueOf;
                pb5 pb5Var = pb5.this;
                int i2 = i;
                long j = elapsedRealtime;
                ukd ukdVar = (ukd) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (pb5Var.d && pb5Var.h == i2) {
                    StringBuilder sb = new StringBuilder("URL response after ");
                    sb.append(SystemClock.elapsedRealtime() - j);
                    sb.append(" ms; errorCode=");
                    if (tL_error == null) {
                        valueOf = "none";
                    } else {
                        valueOf = Integer.valueOf(tL_error.code);
                    }
                    sb.append(valueOf);
                    pb5Var.d(sb.toString());
                    pb5Var.i = -1;
                    nm.r(pb5Var.o);
                    if (ukdVar != null && !TextUtils.isEmpty(ukdVar.url)) {
                        long currentTime = (ukdVar.expires - ConnectionsManager.getInstance(pb5Var.a).getCurrentTime()) * 1000;
                        pb5Var.d("URL expires=" + ukdVar.expires + ", remaining=" + currentTime + " ms");
                        if (currentTime <= 0) {
                            pb5Var.f("received expired streaming URL");
                            return;
                        }
                        nm.i3(pb5Var.n, currentTime);
                        String str = ukdVar.url;
                        long elapsedRealtime2 = SystemClock.elapsedRealtime();
                        pb5Var.d("opening websocket; attempt=" + i2);
                        try {
                            h0g h0gVar = new h0g();
                            h0gVar.b = (short) 10000;
                            e0g a = h0gVar.a(str);
                            pb5Var.k = a;
                            ob5 ob5Var = new ob5(pb5Var, i2, elapsedRealtime2);
                            tm4 tm4Var = a.d;
                            synchronized (((ArrayList) tm4Var.d)) {
                                ((ArrayList) tm4Var.d).add(ob5Var);
                                tm4Var.b = true;
                            }
                            nm.i3(pb5Var.o, 30000L);
                            e0g e0gVar = pb5Var.k;
                            e0gVar.getClass();
                            int i3 = 0;
                            qu2 qu2Var = new qu2("ConnectThread", e0gVar, 3, (byte) 0);
                            tm4 tm4Var2 = e0gVar.d;
                            if (tm4Var2 != null) {
                                ArrayList arrayList = (ArrayList) tm4Var2.u();
                                int size = arrayList.size();
                                while (i3 < size) {
                                    Object obj3 = arrayList.get(i3);
                                    i3++;
                                    ob5 ob5Var2 = (ob5) obj3;
                                    try {
                                        try {
                                            ob5Var2.getClass();
                                        } catch (Throwable unused) {
                                            ob5Var2.getClass();
                                        }
                                    } catch (Throwable unused2) {
                                    }
                                }
                            }
                            qu2Var.start();
                            return;
                        } catch (Exception e) {
                            pb5Var.f("could not open websocket: ".concat(e.getClass().getSimpleName()));
                            return;
                        }
                    }
                    pb5Var.f("could not obtain streaming URL");
                    return;
                }
                pb5Var.d("ignoring stale URL response; attempt=" + i2);
            }
        });
    }

    public final void f(String str) {
        if (!this.d) {
            return;
        }
        a();
        int i = this.j;
        this.j = i + 1;
        long min = Math.min(30000L, 1000 << Math.min(i, 5)) + ((long) (Math.random() * 500.0d));
        d(str + "; retrying in " + min + " ms");
        nm.i3(this.m, min);
    }

    public final void g(String str) {
        d("send -> " + str);
        e0g e0gVar = this.k;
        e0gVar.getClass();
        ?? obj = new Object();
        obj.a = true;
        obj.e = 1;
        if (str != null && str.length() != 0) {
            obj.c(bo7.a(str));
        } else {
            obj.g = null;
        }
        e0gVar.g(obj);
    }

    public final void h() {
        if (!this.d) {
            return;
        }
        d("stopping");
        this.d = false;
        a();
    }
}
