package defpackage;

import android.graphics.BitmapFactory;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class it9 implements ax7 {
    public int H;
    public volatile String I;
    public String J;
    public g6c K;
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
    public final ht9 s;
    public boolean w;
    public boolean x;
    public boolean y;

    public it9(int i, String str, boolean z, int i2, int i3, int i4, sr9 sr9Var) {
        this.a = i;
        this.b = str;
        this.c = z;
        this.d = false;
        this.e = false;
        this.f = i2;
        this.h = i3;
        this.n = i4;
        this.r = null;
        this.s = sr9Var;
    }

    public final void a(String str) {
        int i;
        boolean z;
        if (!this.x && !this.y) {
            this.I = str;
            ex7 f = ex7.f(this.a);
            f.a(this, ex7.W1);
            f.a(this, ex7.X1);
            f.a(this, ex7.Y1);
            if (this.c) {
                i = 33554432;
            } else if (this.d) {
                i = 50331648;
            } else if (this.e) {
                i = 67108864;
            } else {
                i = 16777216;
            }
            pg4 I = pg4.I(this.a);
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
                    pg4.I(this.a).b(this.I, false);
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

    public final void c(g6c g6cVar, g6c g6cVar2) {
        String str;
        ?? tLMethod = new TLMethod();
        tLMethod.peer = new TLObject();
        if (this.c) {
            TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
            tL_inputMediaUploadedDocument.file = g6cVar;
            tL_inputMediaUploadedDocument.mime_type = "video/mp4";
            ?? tLObject = new TLObject();
            tLObject.supports_streaming = true;
            tLObject.duration = this.n;
            tLObject.w = this.f;
            tLObject.h = this.h;
            tL_inputMediaUploadedDocument.attributes.add(tLObject);
            tLMethod.media = tL_inputMediaUploadedDocument;
        } else {
            boolean z = this.d;
            boolean z2 = this.e;
            if (!z && !z2) {
                TLRPC.TL_inputMediaUploadedPhoto tL_inputMediaUploadedPhoto = new TLRPC.TL_inputMediaUploadedPhoto();
                tL_inputMediaUploadedPhoto.file = g6cVar;
                tLMethod.media = tL_inputMediaUploadedPhoto;
            } else {
                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument2 = new TLRPC.TL_inputMediaUploadedDocument();
                tL_inputMediaUploadedDocument2.file = g6cVar;
                TLRPC.Document document = this.r;
                if (z2) {
                    str = "application/octet-stream";
                } else if (document == null || (str = document.mime_type) == null) {
                    str = "audio/mpeg";
                }
                tL_inputMediaUploadedDocument2.mime_type = str;
                if (document != null) {
                    if (z2) {
                        ArrayList<u0c> arrayList = document.attributes;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            u0c u0cVar = arrayList.get(i);
                            i++;
                            u0c u0cVar2 = u0cVar;
                            if (u0cVar2 instanceof x0c) {
                                tL_inputMediaUploadedDocument2.attributes.add(u0cVar2);
                            }
                        }
                    } else {
                        tL_inputMediaUploadedDocument2.attributes.addAll(document.attributes);
                    }
                }
                if (z2) {
                    tL_inputMediaUploadedDocument2.force_file = true;
                    if (g6cVar2 != null) {
                        tL_inputMediaUploadedDocument2.thumb = g6cVar2;
                        tL_inputMediaUploadedDocument2.flags |= 4;
                    }
                }
                tLMethod.media = tL_inputMediaUploadedDocument2;
            }
        }
        this.H = ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new yj5(this, (byte) 25));
    }

    public final void d() {
        int i;
        int i2;
        if (!this.w && !this.x && !this.y) {
            this.w = true;
            if (this.c) {
                ht9 ht9Var = this.s;
                int i3 = this.f;
                if (i3 > 0 && (i2 = this.h) > 0) {
                    ht9Var.b(i3, i2);
                }
                a(this.b);
            } else if (this.e) {
                Utilities.e.b(new gt9(this, (byte) 0));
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
                Utilities.e.b(new gt9(this, (byte) 1));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        float f;
        g6c g6cVar;
        if (i2 == this.a && !this.x && !this.y) {
            String str = (String) objArr[0];
            if (this.I != null && this.I.equals(str)) {
                if (i == ex7.W1) {
                    g6c g6cVar2 = (g6c) objArr[1];
                    if (this.e && !this.L && !TextUtils.isEmpty(this.J)) {
                        this.K = g6cVar2;
                        this.L = true;
                        this.I = this.J;
                        pg4.I(this.a).k0(false, 16777216, this.I, true);
                    } else if (this.e && this.L) {
                        c(this.K, g6cVar2);
                    } else {
                        c(g6cVar2, null);
                    }
                } else if (i == ex7.X1) {
                    if (this.e && this.L && (g6cVar = this.K) != null) {
                        c(g6cVar, null);
                        return;
                    }
                    this.y = true;
                    e();
                    this.s.a();
                } else if (i == ex7.Y1) {
                    long longValue = ((Long) objArr[1]).longValue();
                    long longValue2 = ((Long) objArr[2]).longValue();
                    ht9 ht9Var = this.s;
                    if (!this.L) {
                        if (longValue2 > 0) {
                            f = ((float) longValue) / ((float) longValue2);
                        } else {
                            f = 0.0f;
                        }
                        ht9Var.g(f);
                    }
                }
            }
        }
    }

    public final void e() {
        ex7 f = ex7.f(this.a);
        f.n(this, ex7.W1);
        f.n(this, ex7.X1);
        f.n(this, ex7.Y1);
    }

    public it9(int i, String str, TLRPC.Document document, rr9 rr9Var) {
        this.a = i;
        this.b = str;
        this.c = false;
        this.d = true;
        this.e = false;
        this.f = 0;
        this.h = 0;
        this.n = 0;
        this.r = document;
        this.s = rr9Var;
    }

    public it9(int i, String str, TLRPC.Document document, qr9 qr9Var) {
        this.a = i;
        this.b = str;
        this.c = false;
        this.d = false;
        this.e = true;
        this.f = 0;
        this.h = 0;
        this.n = 0;
        this.r = document;
        this.s = qr9Var;
    }
}
