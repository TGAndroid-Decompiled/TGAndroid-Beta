package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Wallet.c;
public final class v85 {
    public final int a;
    public final String b;
    public final c c;
    public boolean d;
    public boolean e;
    public String f;
    public int g;
    public int h;
    public int j;
    public x7g k;
    public long l;
    public int i = -1;
    public final r85 m = new Runnable(this) {
        public final v85 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            v85 v85Var = this.b;
            switch (b) {
                case 0:
                    v85Var.e();
                    return;
                case 1:
                    if (v85Var.d) {
                        v85Var.d("URL expired; renewing connection");
                        v85Var.a();
                        v85Var.e();
                        return;
                    }
                    return;
                default:
                    v85Var.f("connection or subscription timed out");
                    return;
            }
        }
    };
    public final r85 n = new Runnable(this) {
        public final v85 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            v85 v85Var = this.b;
            switch (b) {
                case 0:
                    v85Var.e();
                    return;
                case 1:
                    if (v85Var.d) {
                        v85Var.d("URL expired; renewing connection");
                        v85Var.a();
                        v85Var.e();
                        return;
                    }
                    return;
                default:
                    v85Var.f("connection or subscription timed out");
                    return;
            }
        }
    };
    public final r85 o = new Runnable(this) {
        public final v85 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            v85 v85Var = this.b;
            switch (b) {
                case 0:
                    v85Var.e();
                    return;
                case 1:
                    if (v85Var.d) {
                        v85Var.d("URL expired; renewing connection");
                        v85Var.a();
                        v85Var.e();
                        return;
                    }
                    return;
                default:
                    v85Var.f("connection or subscription timed out");
                    return;
            }
        }
    };
    public final bt3 p = new bt3(this, (byte) 13);

    public v85(int i, String str, c cVar) {
        this.a = i;
        this.b = str;
        this.c = cVar;
    }

    public static String b(y7g y7gVar) {
        String str;
        am5 am5Var;
        switch (y7gVar.a) {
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
        if ((y7gVar instanceof vz7) && (am5Var = ((vz7) y7gVar).b) != null) {
            StringBuilder l = c50.l(str, ", HTTP ");
            l.append(am5Var.b);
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
        pm.r(this.m);
        pm.r(this.n);
        pm.r(this.o);
        pm.r(this.p);
        if (this.i >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.i, true);
            this.i = -1;
        }
        x7g x7gVar = this.k;
        this.k = null;
        if (x7gVar != null) {
            x7gVar.c();
        }
    }

    public final boolean c(x7g x7gVar, int i) {
        if (this.d && this.k == x7gVar && this.h == i) {
            return true;
        }
        return false;
    }

    public final void d(String str) {
        qe4.b("[gram-wallet-streaming] account=" + this.a + " generation=" + this.h + " " + str);
    }

    public final void e() {
        if (!this.d) {
            return;
        }
        pm.r(this.m);
        final int i = this.h + 1;
        this.h = i;
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        d("requesting streaming URL; retry=" + this.j);
        pm.i3(this.o, 30000L);
        this.i = ConnectionsManager.getInstance(this.a).sendRequestTyped(new e9e((byte) 10), new mc((byte) 0), new rjf() {
            @Override
            public final void a(Object obj, Object obj2) {
                Object valueOf;
                v85 v85Var = v85.this;
                int i2 = i;
                long j = elapsedRealtime;
                ptd ptdVar = (ptd) obj;
                jxb jxbVar = (jxb) obj2;
                if (v85Var.d && v85Var.h == i2) {
                    StringBuilder sb = new StringBuilder("URL response after ");
                    sb.append(SystemClock.elapsedRealtime() - j);
                    sb.append(" ms; errorCode=");
                    if (jxbVar == null) {
                        valueOf = "none";
                    } else {
                        valueOf = Integer.valueOf(jxbVar.code);
                    }
                    sb.append(valueOf);
                    v85Var.d(sb.toString());
                    v85Var.i = -1;
                    pm.r(v85Var.o);
                    if (ptdVar != null && !TextUtils.isEmpty(ptdVar.url)) {
                        long currentTime = (ptdVar.expires - ConnectionsManager.getInstance(v85Var.a).getCurrentTime()) * 1000;
                        v85Var.d("URL expires=" + ptdVar.expires + ", remaining=" + currentTime + " ms");
                        if (currentTime <= 0) {
                            v85Var.f("received expired streaming URL");
                            return;
                        }
                        pm.i3(v85Var.n, currentTime);
                        String str = ptdVar.url;
                        long elapsedRealtime2 = SystemClock.elapsedRealtime();
                        v85Var.d("opening websocket; attempt=" + i2);
                        try {
                            a8g a8gVar = new a8g();
                            a8gVar.b = (short) 10000;
                            x7g a = a8gVar.a(str);
                            v85Var.k = a;
                            u85 u85Var = new u85(v85Var, i2, elapsedRealtime2);
                            gk4 gk4Var = a.d;
                            synchronized (((ArrayList) gk4Var.d)) {
                                ((ArrayList) gk4Var.d).add(u85Var);
                                gk4Var.b = true;
                            }
                            pm.i3(v85Var.o, 30000L);
                            x7g x7gVar = v85Var.k;
                            x7gVar.getClass();
                            int i3 = 0;
                            at2 at2Var = new at2("ConnectThread", x7gVar, 3, (byte) 0);
                            gk4 gk4Var2 = x7gVar.d;
                            if (gk4Var2 != null) {
                                ArrayList arrayList = (ArrayList) gk4Var2.v();
                                int size = arrayList.size();
                                while (i3 < size) {
                                    Object obj3 = arrayList.get(i3);
                                    i3++;
                                    u85 u85Var2 = (u85) obj3;
                                    try {
                                        try {
                                            u85Var2.getClass();
                                        } catch (Throwable unused) {
                                            u85Var2.getClass();
                                        }
                                    } catch (Throwable unused2) {
                                    }
                                }
                            }
                            at2Var.start();
                            return;
                        } catch (Exception e) {
                            v85Var.f("could not open websocket: ".concat(e.getClass().getSimpleName()));
                            return;
                        }
                    }
                    v85Var.f("could not obtain streaming URL");
                    return;
                }
                v85Var.d("ignoring stale URL response; attempt=" + i2);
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
        pm.i3(this.m, min);
    }

    public final void g(String str) {
        d("send -> " + str);
        x7g x7gVar = this.k;
        x7gVar.getClass();
        ?? obj = new Object();
        obj.a = true;
        obj.e = 1;
        if (str != null && str.length() != 0) {
            obj.c(vj7.a(str));
        } else {
            obj.g = null;
        }
        x7gVar.g(obj);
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
