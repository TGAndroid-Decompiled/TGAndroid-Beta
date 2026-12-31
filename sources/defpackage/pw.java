package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.l;
public final class pw extends View implements zse {
    public final gm5 a;
    public final iy b;
    public gx c;
    public gx d;
    public boolean e;
    public boolean f;
    public final ImageReceiver h;
    public ey n;
    public TLObject r;
    public final int s;
    public final int w;
    public int x;

    public pw(Activity activity, gm5 gm5Var, iy iyVar) {
        super(activity);
        this.s = pm.M(18.0f);
        this.w = pm.M(10.0f);
        this.a = gm5Var;
        this.b = iyVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.h = imageReceiver;
        imageReceiver.o0(pm.M(6.0f));
    }

    @Override
    public final void f(ArrayList arrayList) {
        gx gxVar = this.c;
        if (gxVar != null) {
            arrayList.add(gxVar);
        }
        gx gxVar2 = this.d;
        if (gxVar2 != null) {
            arrayList.add(gxVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gx gxVar = this.c;
        if (gxVar != null) {
            gxVar.k(this);
        }
        gx gxVar2 = this.d;
        if (gxVar2 != null) {
            gxVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gx gxVar = this.c;
        if (gxVar != null) {
            gxVar.h(this);
        }
        gx gxVar2 = this.d;
        if (gxVar2 != null) {
            gxVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        if (this.n != null) {
            if (this.f) {
                this.h.g(canvas);
            }
            canvas.save();
            canvas.translate(this.s, pm.M(10.0f));
            gx gxVar = this.c;
            gm5 gm5Var = this.a;
            int i2 = 0;
            if (gxVar != null) {
                l.s(gm5Var, canvas, this, 0);
                this.c.d(canvas, this);
                i = 1;
            } else {
                i = 0;
            }
            float f = 0.0f;
            if (this.d != null) {
                canvas.translate(0.0f, this.x);
                l.s(gm5Var, canvas, this, i);
                this.d.d(canvas, this);
            }
            canvas.restore();
            if (this.e) {
                iy iyVar = this.b;
                if (iyVar == null || !iyVar.K) {
                    f = pm.M(17.0f);
                }
                float f2 = f;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (iyVar != null && iyVar.K) {
                    i2 = pm.M(17.0f);
                }
                canvas.drawLine(f2, measuredHeight, measuredWidth - i2, getMeasuredHeight() - 1, l.w1);
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence g;
        CharSequence g2;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        gx gxVar = this.c;
        iy iyVar = this.b;
        gm5 gm5Var = this.a;
        if (gxVar != null && (g2 = l.g(gm5Var, iyVar, gxVar)) != null) {
            spannableStringBuilder.append(g2);
        }
        gx gxVar2 = this.d;
        if (gxVar2 != null && (g = l.g(gm5Var, iyVar, gxVar2)) != null) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append(g);
        }
        if (spannableStringBuilder.length() == 0) {
            return;
        }
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) rf6.M0(2131754853, null));
        accessibilityNodeInfo.setText(spannableStringBuilder);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        TLRPC.Photo photo;
        ImageReceiver imageReceiver;
        int i3;
        int i4;
        int i5;
        float f;
        int i6;
        int i7;
        String str;
        Layout.Alignment alignment;
        int M;
        int size = View.MeasureSpec.getSize(i);
        ey eyVar = this.n;
        if (eyVar.b != eyVar.a.articles.size() - 1) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        ey eyVar2 = this.n;
        jmc jmcVar = eyVar2.a.articles.get(eyVar2.b);
        int M2 = pm.M(oia.V0 - 16);
        long j = jmcVar.photo_id;
        int i8 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        iy iyVar = this.b;
        if (i8 != 0) {
            if (iyVar != null) {
                photo = hy.f(iyVar.I, j);
            } else {
                photo = hy.d(j, this.r);
            }
        } else {
            photo = null;
        }
        ImageReceiver imageReceiver2 = this.h;
        if (photo != null) {
            this.f = true;
            TLRPC.PhotoSize y = le4.y(photo.sizes, pm.b1(false), false, null, false);
            TLRPC.PhotoSize y2 = le4.y(photo.sizes, 80, true, null, false);
            if (y == y2) {
                y2 = null;
            }
            imageReceiver2.X(tq5.j(y, photo), "64_64", tq5.j(y2, photo), "64_64_b", null, y.size, null, this.r, 1);
            imageReceiver = imageReceiver2;
        } else {
            imageReceiver = imageReceiver2;
            this.f = false;
        }
        int M3 = pm.M(60.0f);
        int M4 = size - pm.M(36.0f);
        if (this.f) {
            float M5 = pm.M(44.0f);
            imageReceiver.g0((size - M) - pm.M(8.0f), pm.M(8.0f), M5, M5);
            M4 = (int) (M4 - (imageReceiver.Q0 + pm.M(6.0f)));
        }
        int M6 = pm.M(18.0f);
        String str2 = jmcVar.title;
        if (str2 != null) {
            i4 = M4;
            i5 = 1;
            i3 = M3;
            f = 6.0f;
            this.c = l.n(this.a, this, str2, null, i4, this.w, this.n, Layout.Alignment.ALIGN_NORMAL, 3, this.b);
        } else {
            i3 = M3;
            i4 = M4;
            i5 = 1;
            f = 6.0f;
        }
        gx gxVar = this.c;
        int i9 = this.s;
        int i10 = this.w;
        if (gxVar != null) {
            int lineCount = gxVar.d.getLineCount();
            i6 = 4 - lineCount;
            this.x = dd8.v(f, this.c.d.getHeight(), M2);
            M6 = this.c.d.getHeight() + M6;
            int i11 = 0;
            while (true) {
                if (i11 < lineCount) {
                    if (this.c.d.getLineLeft(i11) != 0.0f) {
                        i7 = i5;
                        break;
                    }
                    i11++;
                } else {
                    i7 = 0;
                    break;
                }
            }
            gx gxVar2 = this.c;
            gxVar2.s = i9;
            gxVar2.w = i10;
        } else {
            this.x = 0;
            i6 = 4;
            i7 = 0;
        }
        int i12 = i6;
        if (jmcVar.published_date != 0 && !TextUtils.isEmpty(jmcVar.author)) {
            String format = rf6.D0().h0().format(jmcVar.published_date * 1000);
            String str3 = jmcVar.author;
            Object[] objArr = new Object[2];
            objArr[0] = format;
            objArr[i5] = str3;
            str = rf6.a0(null, null, 2131753993, objArr);
        } else if (!TextUtils.isEmpty(jmcVar.author)) {
            Object[] objArr2 = new Object[i5];
            objArr2[0] = jmcVar.author;
            str = rf6.a0(null, null, 2131754009, objArr2);
        } else if (jmcVar.published_date != 0) {
            str = rf6.D0().h0().format(jmcVar.published_date * 1000);
        } else if (!TextUtils.isEmpty(jmcVar.description)) {
            str = jmcVar.description;
        } else {
            str = jmcVar.url;
        }
        int i13 = this.x + i10;
        String str4 = str;
        ey eyVar3 = this.n;
        if ((iyVar != null && iyVar.K) || i7 != 0) {
            alignment = o3b.a();
        } else {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        }
        gx n = l.n(this.a, this, str4, null, i4, i13, eyVar3, alignment, i12, this.b);
        this.d = n;
        if (n != null) {
            int height = n.d.getHeight() + M6;
            if (this.c != null) {
                height = dd8.v(f, M2, height);
            }
            M6 = height;
            gx gxVar3 = this.d;
            gxVar3.s = i9;
            gxVar3.w = i10 + this.x;
        }
        setMeasuredDimension(size, Math.max(i3, M6) + (this.e ? 1 : 0));
    }
}
