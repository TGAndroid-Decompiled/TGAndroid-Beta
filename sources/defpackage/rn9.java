package defpackage;

import android.graphics.BitmapFactory;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class rn9 implements ss7 {
    public int H;
    public volatile String I;
    public String J;
    public k1c K;
    public boolean L;
    public final int a;
    public final String b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final int h;
    public final int n;
    public final TLRPC.Document r;
    public final qn9 s;
    public boolean w;
    public boolean x;
    public boolean y;

    public rn9(int i, String str, boolean z, int i2, int i3, int i4, bm9 bm9Var) {
        this.a = i;
        this.b = str;
        this.c = z;
        this.d = false;
        this.e = false;
        this.f = i2;
        this.h = i3;
        this.n = i4;
        this.r = null;
        this.s = bm9Var;
    }

    public final void a(String str) {
        int i;
        boolean z;
        if (!this.x && !this.y) {
            this.I = str;
            ws7 f = ws7.f(this.a);
            f.a(this, ws7.W1);
            f.a(this, ws7.X1);
            f.a(this, ws7.Y1);
            if (this.c) {
                i = 33554432;
            } else if (this.d) {
                i = 50331648;
            } else if (this.e) {
                i = 67108864;
            } else {
                i = 16777216;
            }
            le4 I = le4.I(this.a);
            String str2 = this.I;
            if (!this.c && !this.d && !this.e) {
                z = true;
            } else {
                z = false;
            }
            I.k0(false, i, str2, z);
        }
    }

    public final void b() {
        if (!this.y && !this.x) {
            this.x = true;
            try {
                if (this.I != null) {
                    le4.I(this.a).b(this.I, false);
                }
            } catch (Throwable unused) {
            }
            if (this.H != 0) {
                ConnectionsManager.getInstance(this.a).cancelRequest(this.H, true);
                this.H = 0;
            }
            e();
        }
    }

    public final void c(k1c k1cVar, k1c k1cVar2) {
        String str;
        ?? tLMethod = new TLMethod();
        tLMethod.peer = new TLObject();
        if (this.c) {
            v2c v2cVar = new v2c();
            v2cVar.file = k1cVar;
            v2cVar.mime_type = "video/mp4";
            ?? tLObject = new TLObject();
            tLObject.supports_streaming = true;
            tLObject.duration = this.n;
            tLObject.w = this.f;
            tLObject.h = this.h;
            v2cVar.attributes.add(tLObject);
            tLMethod.media = v2cVar;
        } else {
            boolean z = this.d;
            boolean z2 = this.e;
            if (!z && !z2) {
                v2c v2cVar2 = new v2c();
                v2cVar2.file = k1cVar;
                tLMethod.media = v2cVar2;
            } else {
                v2c v2cVar3 = new v2c();
                v2cVar3.file = k1cVar;
                TLRPC.Document document = this.r;
                if (z2) {
                    str = "application/octet-stream";
                } else if (document == null || (str = document.mime_type) == null) {
                    str = "audio/mpeg";
                }
                v2cVar3.mime_type = str;
                if (document != null) {
                    if (z2) {
                        ArrayList<jvb> arrayList = document.attributes;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            jvb jvbVar = arrayList.get(i);
                            i++;
                            jvb jvbVar2 = jvbVar;
                            if (jvbVar2 instanceof mvb) {
                                v2cVar3.attributes.add(jvbVar2);
                            }
                        }
                    } else {
                        v2cVar3.attributes.addAll(document.attributes);
                    }
                }
                if (z2) {
                    v2cVar3.force_file = true;
                    if (k1cVar2 != null) {
                        v2cVar3.thumb = k1cVar2;
                        v2cVar3.flags |= 4;
                    }
                }
                tLMethod.media = v2cVar3;
            }
        }
        this.H = ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new zg5(this, (byte) 25));
    }

    public final void d() {
        int i;
        int i2;
        if (!this.w && !this.x && !this.y) {
            this.w = true;
            if (this.c) {
                qn9 qn9Var = this.s;
                int i3 = this.f;
                if (i3 > 0 && (i2 = this.h) > 0) {
                    qn9Var.b(i3, i2);
                }
                a(this.b);
            } else if (this.e) {
                Utilities.e.b(new pn9(this, (byte) 0));
            } else if (this.d) {
                a(this.b);
            } else {
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFile(this.b, options);
                    int i4 = options.outWidth;
                    if (i4 > 0 && (i = options.outHeight) > 0) {
                        this.s.b(i4, i);
                    }
                } catch (Exception unused) {
                }
                Utilities.e.b(new pn9(this, (byte) 1));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        float f;
        k1c k1cVar;
        if (i2 == this.a && !this.x && !this.y) {
            String str = (String) objArr[0];
            if (this.I != null && this.I.equals(str)) {
                if (i == ws7.W1) {
                    k1c k1cVar2 = (k1c) objArr[1];
                    if (this.e && !this.L && !TextUtils.isEmpty(this.J)) {
                        this.K = k1cVar2;
                        this.L = true;
                        this.I = this.J;
                        le4.I(this.a).k0(false, 16777216, this.I, true);
                    } else if (this.e && this.L) {
                        c(this.K, k1cVar2);
                    } else {
                        c(k1cVar2, null);
                    }
                } else if (i == ws7.X1) {
                    if (this.e && this.L && (k1cVar = this.K) != null) {
                        c(k1cVar, null);
                        return;
                    }
                    this.y = true;
                    e();
                    this.s.a();
                } else if (i == ws7.Y1) {
                    long longValue = ((Long) objArr[1]).longValue();
                    long longValue2 = ((Long) objArr[2]).longValue();
                    qn9 qn9Var = this.s;
                    if (!this.L) {
                        if (longValue2 > 0) {
                            f = ((float) longValue) / ((float) longValue2);
                        } else {
                            f = 0.0f;
                        }
                        qn9Var.g(f);
                    }
                }
            }
        }
    }

    public final void e() {
        ws7 f = ws7.f(this.a);
        f.n(this, ws7.W1);
        f.n(this, ws7.X1);
        f.n(this, ws7.Y1);
    }

    public rn9(int i, String str, TLRPC.Document document, am9 am9Var) {
        this.a = i;
        this.b = str;
        this.c = false;
        this.d = true;
        this.e = false;
        this.f = 0;
        this.h = 0;
        this.n = 0;
        this.r = document;
        this.s = am9Var;
    }

    public rn9(int i, String str, TLRPC.Document document, zl9 zl9Var) {
        this.a = i;
        this.b = str;
        this.c = false;
        this.d = false;
        this.e = true;
        this.f = 0;
        this.h = 0;
        this.n = 0;
        this.r = document;
        this.s = zl9Var;
    }
}
