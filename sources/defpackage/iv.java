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
public final class iv extends View implements xpb {
    public final al5 a;
    public final dx b;
    public bw c;
    public bw d;
    public boolean e;
    public boolean f;
    public final ImageReceiver h;
    public zw n;
    public TLObject r;
    public final int s;
    public final int w;
    public int x;

    public iv(Activity activity, al5 al5Var, dx dxVar) {
        super(activity);
        this.s = hl.M(18.0f);
        this.w = hl.M(10.0f);
        this.a = al5Var;
        this.b = dxVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.h = imageReceiver;
        imageReceiver.q0(hl.M(6.0f));
    }

    @Override
    public final void k(ArrayList arrayList) {
        bw bwVar = this.c;
        if (bwVar != null) {
            arrayList.add(bwVar);
        }
        bw bwVar2 = this.d;
        if (bwVar2 != null) {
            arrayList.add(bwVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        bw bwVar = this.c;
        if (bwVar != null) {
            bwVar.k(this);
        }
        bw bwVar2 = this.d;
        if (bwVar2 != null) {
            bwVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bw bwVar = this.c;
        if (bwVar != null) {
            bwVar.h(this);
        }
        bw bwVar2 = this.d;
        if (bwVar2 != null) {
            bwVar2.h(this);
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
            canvas.translate(this.s, hl.M(10.0f));
            bw bwVar = this.c;
            al5 al5Var = this.a;
            int i2 = 0;
            if (bwVar != null) {
                o.s(al5Var, canvas, this, 0);
                this.c.d(canvas, this);
                i = 1;
            } else {
                i = 0;
            }
            float f = 0.0f;
            if (this.d != null) {
                canvas.translate(0.0f, this.x);
                o.s(al5Var, canvas, this, i);
                this.d.d(canvas, this);
            }
            canvas.restore();
            if (this.e) {
                dx dxVar = this.b;
                if (dxVar == null || !dxVar.H) {
                    f = hl.M(17.0f);
                }
                float f2 = f;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (dxVar != null && dxVar.H) {
                    i2 = hl.M(17.0f);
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
        bw bwVar = this.c;
        dx dxVar = this.b;
        al5 al5Var = this.a;
        if (bwVar != null && (g2 = o.g(al5Var, dxVar, bwVar)) != null) {
            spannableStringBuilder.append(g2);
        }
        bw bwVar2 = this.d;
        if (bwVar2 != null && (g = o.g(al5Var, dxVar, bwVar2)) != null) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append(g);
        }
        if (spannableStringBuilder.length() == 0) {
            return;
        }
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) xd6.M0(2131754853, null));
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
        zw zwVar = this.n;
        if (zwVar.b != zwVar.a.articles.size() - 1) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        zw zwVar2 = this.n;
        TL_iv.pageRelatedArticle pagerelatedarticle = zwVar2.a.articles.get(zwVar2.b);
        int M2 = hl.M(qia.V0 - 16);
        long j = pagerelatedarticle.photo_id;
        int i8 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        dx dxVar = this.b;
        if (i8 != 0) {
            if (dxVar != null) {
                photo = cx.e(dxVar.F, j);
            } else {
                photo = cx.d(j, this.r);
            }
        } else {
            photo = null;
        }
        ImageReceiver imageReceiver2 = this.h;
        if (photo != null) {
            this.f = true;
            TLRPC.PhotoSize x = zc4.x(photo.sizes, hl.Z0(false), false, null, false);
            TLRPC.PhotoSize x2 = zc4.x(photo.sizes, 80, true, null, false);
            if (x == x2) {
                x2 = null;
            }
            imageReceiver2.Z(mp5.i(x, photo), "64_64", mp5.i(x2, photo), "64_64_b", null, x.size, null, this.r, 1);
            imageReceiver = imageReceiver2;
        } else {
            imageReceiver = imageReceiver2;
            this.f = false;
        }
        int M3 = hl.M(60.0f);
        int M4 = size - hl.M(36.0f);
        if (this.f) {
            float M5 = hl.M(44.0f);
            imageReceiver.i0((size - M) - hl.M(8.0f), hl.M(8.0f), M5, M5);
            M4 = (int) (M4 - (imageReceiver.N0 + hl.M(6.0f)));
        }
        int M6 = hl.M(18.0f);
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
        bw bwVar = this.c;
        int i9 = this.s;
        int i10 = this.w;
        if (bwVar != null) {
            int lineCount = bwVar.d.getLineCount();
            i6 = 4 - lineCount;
            this.x = jl9.v(f, this.c.d.getHeight(), M2);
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
            bw bwVar2 = this.c;
            bwVar2.s = i9;
            bwVar2.w = i10;
        } else {
            this.x = 0;
            i6 = 4;
            i7 = 0;
        }
        int i12 = i6;
        if (pagerelatedarticle.published_date != 0 && !TextUtils.isEmpty(pagerelatedarticle.author)) {
            String format = xd6.D0().h0().format(pagerelatedarticle.published_date * 1000);
            String str3 = pagerelatedarticle.author;
            Object[] objArr = new Object[2];
            objArr[0] = format;
            objArr[i5] = str3;
            str = xd6.a0(null, null, 2131754025, objArr);
        } else if (!TextUtils.isEmpty(pagerelatedarticle.author)) {
            Object[] objArr2 = new Object[i5];
            objArr2[0] = pagerelatedarticle.author;
            str = xd6.a0(null, null, 2131754041, objArr2);
        } else if (pagerelatedarticle.published_date != 0) {
            str = xd6.D0().h0().format(pagerelatedarticle.published_date * 1000);
        } else if (!TextUtils.isEmpty(pagerelatedarticle.description)) {
            str = pagerelatedarticle.description;
        } else {
            str = pagerelatedarticle.url;
        }
        int i13 = this.x + i10;
        String str4 = str;
        zw zwVar3 = this.n;
        if ((dxVar != null && dxVar.H) || i7 != 0) {
            alignment = i4b.a();
        } else {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        }
        bw n = o.n(this.a, this, str4, null, i4, i13, zwVar3, alignment, i12, this.b);
        this.d = n;
        if (n != null) {
            int height = n.d.getHeight() + M6;
            if (this.c != null) {
                height = jl9.v(f, M2, height);
            }
            M6 = height;
            bw bwVar3 = this.d;
            bwVar3.s = i9;
            bwVar3.w = i10 + this.x;
        }
        setMeasuredDimension(size, Math.max(i3, M6) + (this.e ? 1 : 0));
    }
}
