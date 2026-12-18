package defpackage;

import android.content.ClipData;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
public final class uz2 implements tz2, wz2 {
    public static uz2 g;
    public final byte a = 0;
    public Object b;
    public byte c;
    public boolean d;
    public Object e;
    public Object f;

    public uz2(uz2 uz2Var) {
        ClipData clipData = (ClipData) uz2Var.b;
        clipData.getClass();
        this.b = clipData;
        byte b = uz2Var.c;
        if (b >= 0) {
            if (b <= 5) {
                this.c = b;
                this.d = uz2Var.d;
                this.e = (Uri) uz2Var.e;
                this.f = (Bundle) uz2Var.f;
                return;
            }
            Locale locale = Locale.US;
            nn6.k("source is out of range of [0, 5] (too high)");
            throw null;
        }
        Locale locale2 = Locale.US;
        nn6.k("source is out of range of [0, 5] (too low)");
        throw null;
    }

    public static synchronized uz2 g(Context context) {
        uz2 uz2Var;
        synchronized (uz2.class) {
            uz2Var = g;
            if (uz2Var == null) {
                uz2Var = new uz2(context);
                g = uz2Var;
            }
        }
        return uz2Var;
    }

    @Override
    public final int a() {
        return this.d ? 1 : 0;
    }

    @Override
    public final ClipData b() {
        return (ClipData) this.b;
    }

    @Override
    public final xz2 build() {
        return new xz2(new uz2(this));
    }

    @Override
    public final void c(Uri uri) {
        this.e = uri;
    }

    @Override
    public final void d(int i) {
        this.d = i;
    }

    @Override
    public final ContentInfo e() {
        return null;
    }

    @Override
    public final int f() {
        return this.c;
    }

    public final int h() {
        byte b;
        synchronized (this.f) {
            b = this.c;
        }
        return b;
    }

    public final void i(int i) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.e;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            cy7 cy7Var = (cy7) it.next();
            if (cy7Var.a.get() == null) {
                copyOnWriteArrayList.remove(cy7Var);
            }
        }
        synchronized (this.f) {
            if (this.d && this.c == i) {
                return;
            }
            this.d = true;
            this.c = i;
            Iterator it2 = ((CopyOnWriteArrayList) this.e).iterator();
            while (it2.hasNext()) {
                cy7 cy7Var2 = (cy7) it2.next();
                cy7Var2.b.execute(new vf7(cy7Var2, (byte) 13));
            }
        }
    }

    @Override
    public final void setExtras(Bundle bundle) {
        this.f = bundle;
    }

    public final String toString() {
        String str;
        String valueOf;
        String str2;
        switch (this.a) {
            case 1:
                Uri uri = (Uri) this.e;
                StringBuilder sb = new StringBuilder("ContentInfoCompat{clip=");
                sb.append(((ClipData) this.b).getDescription());
                sb.append(", source=");
                byte b = this.c;
                if (b != 0) {
                    if (b != 1) {
                        if (b != 2) {
                            if (b != 3) {
                                if (b != 4) {
                                    if (b != 5) {
                                        str = String.valueOf((int) b);
                                    } else {
                                        str = "SOURCE_PROCESS_TEXT";
                                    }
                                } else {
                                    str = "SOURCE_AUTOFILL";
                                }
                            } else {
                                str = "SOURCE_DRAG_AND_DROP";
                            }
                        } else {
                            str = "SOURCE_INPUT_METHOD";
                        }
                    } else {
                        str = "SOURCE_CLIPBOARD";
                    }
                } else {
                    str = "SOURCE_APP";
                }
                sb.append(str);
                sb.append(", flags=");
                boolean z = this.d;
                if (z) {
                    valueOf = "FLAG_CONVERT_TO_PLAIN_TEXT";
                } else {
                    valueOf = String.valueOf(z ? 1 : 0);
                }
                sb.append(valueOf);
                String str3 = "";
                if (uri == null) {
                    str2 = "";
                } else {
                    str2 = ", hasLinkUri(" + uri.toString().length() + ")";
                }
                sb.append(str2);
                if (((Bundle) this.f) != null) {
                    str3 = ", hasExtras";
                }
                return y40.k(sb, str3, "}");
            default:
                return super.toString();
        }
    }

    public uz2(Context context) {
        Executor a = lf0.a();
        this.b = a;
        this.e = new CopyOnWriteArrayList();
        this.f = new Object();
        this.c = (byte) 0;
        a.execute(new dq7(this, context, (byte) 14));
    }

    public uz2() {
    }
}
