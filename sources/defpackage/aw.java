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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;
public final class aw extends View implements stb {
    public final gn5 a;
    public final vx b;
    public tw c;
    public tw d;
    public boolean e;
    public boolean f;
    public final ImageReceiver h;
    public rx n;
    public TLObject r;
    public final int s;
    public final int w;
    public int x;

    public aw(Activity activity, gn5 gn5Var, vx vxVar) {
        super(activity);
        this.s = ul.M(18.0f);
        this.w = ul.M(10.0f);
        this.a = gn5Var;
        this.b = vxVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.h = imageReceiver;
        imageReceiver.q0(ul.M(6.0f));
    }

    @Override
    public final void j(ArrayList arrayList) {
        tw twVar = this.c;
        if (twVar != null) {
            arrayList.add(twVar);
        }
        tw twVar2 = this.d;
        if (twVar2 != null) {
            arrayList.add(twVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        tw twVar = this.c;
        if (twVar != null) {
            twVar.k(this);
        }
        tw twVar2 = this.d;
        if (twVar2 != null) {
            twVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tw twVar = this.c;
        if (twVar != null) {
            twVar.h(this);
        }
        tw twVar2 = this.d;
        if (twVar2 != null) {
            twVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        if (this.n != null) {
            if (this.f) {
                this.h.h(canvas, null);
            }
            canvas.save();
            canvas.translate(this.s, ul.M(10.0f));
            tw twVar = this.c;
            gn5 gn5Var = this.a;
            int i2 = 0;
            if (twVar != null) {
                o.s(gn5Var, canvas, this, 0);
                this.c.d(canvas, this);
                i = 1;
            } else {
                i = 0;
            }
            float f = 0.0f;
            if (this.d != null) {
                canvas.translate(0.0f, this.x);
                o.s(gn5Var, canvas, this, i);
                this.d.d(canvas, this);
            }
            canvas.restore();
            if (this.e) {
                vx vxVar = this.b;
                if (vxVar == null || !vxVar.H) {
                    f = ul.M(17.0f);
                }
                float f2 = f;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (vxVar != null && vxVar.H) {
                    i2 = ul.M(17.0f);
                }
                canvas.drawLine(f2, measuredHeight, measuredWidth - i2, getMeasuredHeight() - 1, o.t1);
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
        tw twVar = this.c;
        vx vxVar = this.b;
        gn5 gn5Var = this.a;
        if (twVar != null && (g2 = o.g(gn5Var, vxVar, twVar)) != null) {
            spannableStringBuilder.append(g2);
        }
        tw twVar2 = this.d;
        if (twVar2 != null && (g = o.g(gn5Var, vxVar, twVar2)) != null) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append(g);
        }
        if (spannableStringBuilder.length() == 0) {
            return;
        }
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) fg6.M0(2131754853, null));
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
        rx rxVar = this.n;
        if (rxVar.b != rxVar.a.articles.size() - 1) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        rx rxVar2 = this.n;
        TL_iv.pageRelatedArticle pagerelatedarticle = rxVar2.a.articles.get(rxVar2.b);
        int M2 = ul.M(fma.U0 - 16);
        long j = pagerelatedarticle.photo_id;
        int i8 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        vx vxVar = this.b;
        if (i8 != 0) {
            if (vxVar != null) {
                photo = ux.e(vxVar.F, j);
            } else {
                photo = ux.d(j, this.r);
            }
        } else {
            photo = null;
        }
        ImageReceiver imageReceiver2 = this.h;
        if (photo != null) {
            this.f = true;
            TLRPC.PhotoSize x = df4.x(photo.sizes, ul.Z0(false), false, null, false);
            TLRPC.PhotoSize x2 = df4.x(photo.sizes, 80, true, null, false);
            if (x == x2) {
                x2 = null;
            }
            imageReceiver2.Z(sr5.i(x, photo), "64_64", sr5.i(x2, photo), "64_64_b", null, x.size, null, this.r, 1);
            imageReceiver = imageReceiver2;
        } else {
            imageReceiver = imageReceiver2;
            this.f = false;
        }
        int M3 = ul.M(60.0f);
        int M4 = size - ul.M(36.0f);
        if (this.f) {
            float M5 = ul.M(44.0f);
            imageReceiver.i0((size - M) - ul.M(8.0f), ul.M(8.0f), M5, M5);
            M4 = (int) (M4 - (imageReceiver.N0 + ul.M(6.0f)));
        }
        int M6 = ul.M(18.0f);
        String str2 = pagerelatedarticle.title;
        if (str2 != null) {
            i4 = M4;
            i5 = 1;
            i3 = M3;
            f = 6.0f;
            this.c = o.n(this.a, this, str2, null, i4, this.w, this.n, Layout.Alignment.ALIGN_NORMAL, 3, this.b);
        } else {
            i3 = M3;
            i4 = M4;
            i5 = 1;
            f = 6.0f;
        }
        tw twVar = this.c;
        int i9 = this.s;
        int i10 = this.w;
        if (twVar != null) {
            int lineCount = twVar.d.getLineCount();
            i6 = 4 - lineCount;
            this.x = to9.w(f, this.c.d.getHeight(), M2);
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
            tw twVar2 = this.c;
            twVar2.s = i9;
            twVar2.w = i10;
        } else {
            this.x = 0;
            i6 = 4;
            i7 = 0;
        }
        int i12 = i6;
        if (pagerelatedarticle.published_date != 0 && !TextUtils.isEmpty(pagerelatedarticle.author)) {
            String format = fg6.D0().h0().format(pagerelatedarticle.published_date * 1000);
            String str3 = pagerelatedarticle.author;
            Object[] objArr = new Object[2];
            objArr[0] = format;
            objArr[i5] = str3;
            str = fg6.a0(null, null, 2131754025, objArr);
        } else if (!TextUtils.isEmpty(pagerelatedarticle.author)) {
            Object[] objArr2 = new Object[i5];
            objArr2[0] = pagerelatedarticle.author;
            str = fg6.a0(null, null, 2131754041, objArr2);
        } else if (pagerelatedarticle.published_date != 0) {
            str = fg6.D0().h0().format(pagerelatedarticle.published_date * 1000);
        } else if (!TextUtils.isEmpty(pagerelatedarticle.description)) {
            str = pagerelatedarticle.description;
        } else {
            str = pagerelatedarticle.url;
        }
        int i13 = this.x + i10;
        String str4 = str;
        rx rxVar3 = this.n;
        if ((vxVar != null && vxVar.H) || i7 != 0) {
            alignment = d8b.a();
        } else {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        }
        tw n = o.n(this.a, this, str4, null, i4, i13, rxVar3, alignment, i12, this.b);
        this.d = n;
        if (n != null) {
            int height = n.d.getHeight() + M6;
            if (this.c != null) {
                height = to9.w(f, M2, height);
            }
            M6 = height;
            tw twVar3 = this.d;
            twVar3.s = i9;
            twVar3.w = i10 + this.x;
        }
        setMeasuredDimension(size, Math.max(i3, M6) + (this.e ? 1 : 0));
    }
}
