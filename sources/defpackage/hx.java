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
public final class hx extends View implements l6c {
    public final iv5 a;
    public final dz b;
    public ay c;
    public ay d;
    public boolean e;
    public boolean f;
    public final ImageReceiver h;
    public zy n;
    public TLObject r;
    public final int s;
    public final int w;
    public int x;

    public hx(Activity activity, iv5 iv5Var, dz dzVar) {
        super(activity);
        this.s = cn.M(18.0f);
        this.w = cn.M(10.0f);
        this.a = iv5Var;
        this.b = dzVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.h = imageReceiver;
        imageReceiver.p0(cn.M(6.0f));
    }

    @Override
    public final void g(ArrayList arrayList) {
        ay ayVar = this.c;
        if (ayVar != null) {
            arrayList.add(ayVar);
        }
        ay ayVar2 = this.d;
        if (ayVar2 != null) {
            arrayList.add(ayVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ay ayVar = this.c;
        if (ayVar != null) {
            ayVar.k(this);
        }
        ay ayVar2 = this.d;
        if (ayVar2 != null) {
            ayVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ay ayVar = this.c;
        if (ayVar != null) {
            ayVar.h(this);
        }
        ay ayVar2 = this.d;
        if (ayVar2 != null) {
            ayVar2.h(this);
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
            canvas.translate(this.s, cn.M(10.0f));
            ay ayVar = this.c;
            iv5 iv5Var = this.a;
            int i2 = 0;
            if (ayVar != null) {
                o.s(iv5Var, canvas, this, 0);
                this.c.d(canvas, this);
                i = 1;
            } else {
                i = 0;
            }
            float f = 0.0f;
            if (this.d != null) {
                canvas.translate(0.0f, this.x);
                o.s(iv5Var, canvas, this, i);
                this.d.d(canvas, this);
            }
            canvas.restore();
            if (this.e) {
                dz dzVar = this.b;
                if (dzVar == null || !dzVar.K) {
                    f = cn.M(17.0f);
                }
                float f2 = f;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (dzVar != null && dzVar.K) {
                    i2 = cn.M(17.0f);
                }
                canvas.drawLine(f2, measuredHeight, measuredWidth - i2, getMeasuredHeight() - 1, o.w1);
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
        ay ayVar = this.c;
        dz dzVar = this.b;
        iv5 iv5Var = this.a;
        if (ayVar != null && (g2 = o.g(iv5Var, dzVar, ayVar)) != null) {
            spannableStringBuilder.append(g2);
        }
        ay ayVar2 = this.d;
        if (ayVar2 != null && (g = o.g(iv5Var, dzVar, ayVar2)) != null) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append(g);
        }
        if (spannableStringBuilder.length() == 0) {
            return;
        }
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) xo6.M0(2131754853, null));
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
        zy zyVar = this.n;
        if (zyVar.b != zyVar.a.articles.size() - 1) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        zy zyVar2 = this.n;
        TL_iv.pageRelatedArticle pagerelatedarticle = zyVar2.a.articles.get(zyVar2.b);
        int M2 = cn.M(yxa.V0 - 16);
        long j = pagerelatedarticle.photo_id;
        int i8 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        dz dzVar = this.b;
        if (i8 != 0) {
            if (dzVar != null) {
                photo = cz.e(dzVar.I, j);
            } else {
                photo = cz.d(j, this.r);
            }
        } else {
            photo = null;
        }
        ImageReceiver imageReceiver2 = this.h;
        if (photo != null) {
            this.f = true;
            TLRPC.PhotoSize y = ok4.y(photo.sizes, cn.b1(false), false, null, false);
            TLRPC.PhotoSize y2 = ok4.y(photo.sizes, 80, true, null, false);
            if (y == y2) {
                y2 = null;
            }
            imageReceiver2.Y(xz5.i(y, photo), "64_64", xz5.i(y2, photo), "64_64_b", null, y.size, null, this.r, 1);
            imageReceiver = imageReceiver2;
        } else {
            imageReceiver = imageReceiver2;
            this.f = false;
        }
        int M3 = cn.M(60.0f);
        int M4 = size - cn.M(36.0f);
        if (this.f) {
            float M5 = cn.M(44.0f);
            imageReceiver.h0((size - M) - cn.M(8.0f), cn.M(8.0f), M5, M5);
            M4 = (int) (M4 - (imageReceiver.Q0 + cn.M(6.0f)));
        }
        int M6 = cn.M(18.0f);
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
        ay ayVar = this.c;
        int i9 = this.s;
        int i10 = this.w;
        if (ayVar != null) {
            int lineCount = ayVar.d.getLineCount();
            i6 = 4 - lineCount;
            this.x = dg9.w(f, this.c.d.getHeight(), M2);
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
            ay ayVar2 = this.c;
            ayVar2.s = i9;
            ayVar2.w = i10;
        } else {
            this.x = 0;
            i6 = 4;
            i7 = 0;
        }
        int i12 = i6;
        if (pagerelatedarticle.published_date != 0 && !TextUtils.isEmpty(pagerelatedarticle.author)) {
            String format = xo6.D0().h0().format(pagerelatedarticle.published_date * 1000);
            String str3 = pagerelatedarticle.author;
            Object[] objArr = new Object[2];
            objArr[0] = format;
            objArr[i5] = str3;
            str = xo6.a0(null, null, 2131753993, objArr);
        } else if (!TextUtils.isEmpty(pagerelatedarticle.author)) {
            Object[] objArr2 = new Object[i5];
            objArr2[0] = pagerelatedarticle.author;
            str = xo6.a0(null, null, 2131754009, objArr2);
        } else if (pagerelatedarticle.published_date != 0) {
            str = xo6.D0().h0().format(pagerelatedarticle.published_date * 1000);
        } else if (!TextUtils.isEmpty(pagerelatedarticle.description)) {
            str = pagerelatedarticle.description;
        } else {
            str = pagerelatedarticle.url;
        }
        int i13 = this.x + i10;
        String str4 = str;
        zy zyVar3 = this.n;
        if ((dzVar != null && dzVar.K) || i7 != 0) {
            alignment = ekb.a();
        } else {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        }
        ay n = o.n(this.a, this, str4, null, i4, i13, zyVar3, alignment, i12, this.b);
        this.d = n;
        if (n != null) {
            int height = n.d.getHeight() + M6;
            if (this.c != null) {
                height = dg9.w(f, M2, height);
            }
            M6 = height;
            ay ayVar3 = this.d;
            ayVar3.s = i9;
            ayVar3.w = i10 + this.x;
        }
        setMeasuredDimension(size, Math.max(i3, M6) + (this.e ? 1 : 0));
    }
}
