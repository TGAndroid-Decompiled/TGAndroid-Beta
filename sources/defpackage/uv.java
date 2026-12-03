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
public final class uv extends View implements xrb {
    public final rm5 a;
    public final px b;
    public nw c;
    public nw d;
    public boolean e;
    public boolean f;
    public final ImageReceiver h;
    public lx n;
    public TLObject r;
    public final int s;
    public final int w;
    public int x;

    public uv(Activity activity, rm5 rm5Var, px pxVar) {
        super(activity);
        this.s = ol.M(18.0f);
        this.w = ol.M(10.0f);
        this.a = rm5Var;
        this.b = pxVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.h = imageReceiver;
        imageReceiver.q0(ol.M(6.0f));
    }

    @Override
    public final void k(ArrayList arrayList) {
        nw nwVar = this.c;
        if (nwVar != null) {
            arrayList.add(nwVar);
        }
        nw nwVar2 = this.d;
        if (nwVar2 != null) {
            arrayList.add(nwVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nw nwVar = this.c;
        if (nwVar != null) {
            nwVar.k(this);
        }
        nw nwVar2 = this.d;
        if (nwVar2 != null) {
            nwVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nw nwVar = this.c;
        if (nwVar != null) {
            nwVar.h(this);
        }
        nw nwVar2 = this.d;
        if (nwVar2 != null) {
            nwVar2.h(this);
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
            canvas.translate(this.s, ol.M(10.0f));
            nw nwVar = this.c;
            rm5 rm5Var = this.a;
            int i2 = 0;
            if (nwVar != null) {
                o.s(rm5Var, canvas, this, 0);
                this.c.d(canvas, this);
                i = 1;
            } else {
                i = 0;
            }
            float f = 0.0f;
            if (this.d != null) {
                canvas.translate(0.0f, this.x);
                o.s(rm5Var, canvas, this, i);
                this.d.d(canvas, this);
            }
            canvas.restore();
            if (this.e) {
                px pxVar = this.b;
                if (pxVar == null || !pxVar.H) {
                    f = ol.M(17.0f);
                }
                float f2 = f;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (pxVar != null && pxVar.H) {
                    i2 = ol.M(17.0f);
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
        nw nwVar = this.c;
        px pxVar = this.b;
        rm5 rm5Var = this.a;
        if (nwVar != null && (g2 = o.g(rm5Var, pxVar, nwVar)) != null) {
            spannableStringBuilder.append(g2);
        }
        nw nwVar2 = this.d;
        if (nwVar2 != null && (g = o.g(rm5Var, pxVar, nwVar2)) != null) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append(g);
        }
        if (spannableStringBuilder.length() == 0) {
            return;
        }
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) of6.M0(2131754853, null));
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
        lx lxVar = this.n;
        if (lxVar.b != lxVar.a.articles.size() - 1) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        lx lxVar2 = this.n;
        TL_iv.pageRelatedArticle pagerelatedarticle = lxVar2.a.articles.get(lxVar2.b);
        int M2 = ol.M(lka.U0 - 16);
        long j = pagerelatedarticle.photo_id;
        int i8 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        px pxVar = this.b;
        if (i8 != 0) {
            if (pxVar != null) {
                photo = ox.e(pxVar.F, j);
            } else {
                photo = ox.d(j, this.r);
            }
        } else {
            photo = null;
        }
        ImageReceiver imageReceiver2 = this.h;
        if (photo != null) {
            this.f = true;
            TLRPC.PhotoSize x = pe4.x(photo.sizes, ol.Z0(false), false, null, false);
            TLRPC.PhotoSize x2 = pe4.x(photo.sizes, 80, true, null, false);
            if (x == x2) {
                x2 = null;
            }
            imageReceiver2.Z(cr5.i(x, photo), "64_64", cr5.i(x2, photo), "64_64_b", null, x.size, null, this.r, 1);
            imageReceiver = imageReceiver2;
        } else {
            imageReceiver = imageReceiver2;
            this.f = false;
        }
        int M3 = ol.M(60.0f);
        int M4 = size - ol.M(36.0f);
        if (this.f) {
            float M5 = ol.M(44.0f);
            imageReceiver.i0((size - M) - ol.M(8.0f), ol.M(8.0f), M5, M5);
            M4 = (int) (M4 - (imageReceiver.N0 + ol.M(6.0f)));
        }
        int M6 = ol.M(18.0f);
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
        nw nwVar = this.c;
        int i9 = this.s;
        int i10 = this.w;
        if (nwVar != null) {
            int lineCount = nwVar.d.getLineCount();
            i6 = 4 - lineCount;
            this.x = cn9.w(f, this.c.d.getHeight(), M2);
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
            nw nwVar2 = this.c;
            nwVar2.s = i9;
            nwVar2.w = i10;
        } else {
            this.x = 0;
            i6 = 4;
            i7 = 0;
        }
        int i12 = i6;
        if (pagerelatedarticle.published_date != 0 && !TextUtils.isEmpty(pagerelatedarticle.author)) {
            String format = of6.D0().h0().format(pagerelatedarticle.published_date * 1000);
            String str3 = pagerelatedarticle.author;
            Object[] objArr = new Object[2];
            objArr[0] = format;
            objArr[i5] = str3;
            str = of6.a0(null, null, 2131754025, objArr);
        } else if (!TextUtils.isEmpty(pagerelatedarticle.author)) {
            Object[] objArr2 = new Object[i5];
            objArr2[0] = pagerelatedarticle.author;
            str = of6.a0(null, null, 2131754041, objArr2);
        } else if (pagerelatedarticle.published_date != 0) {
            str = of6.D0().h0().format(pagerelatedarticle.published_date * 1000);
        } else if (!TextUtils.isEmpty(pagerelatedarticle.description)) {
            str = pagerelatedarticle.description;
        } else {
            str = pagerelatedarticle.url;
        }
        int i13 = this.x + i10;
        String str4 = str;
        lx lxVar3 = this.n;
        if ((pxVar != null && pxVar.H) || i7 != 0) {
            alignment = f6b.a();
        } else {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        }
        nw n = o.n(this.a, this, str4, null, i4, i13, lxVar3, alignment, i12, this.b);
        this.d = n;
        if (n != null) {
            int height = n.d.getHeight() + M6;
            if (this.c != null) {
                height = cn9.w(f, M2, height);
            }
            M6 = height;
            nw nwVar3 = this.d;
            nwVar3.s = i9;
            nwVar3.w = i10 + this.x;
        }
        setMeasuredDimension(size, Math.max(i3, M6) + (this.e ? 1 : 0));
    }
}
