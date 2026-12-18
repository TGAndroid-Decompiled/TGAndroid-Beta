package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class of4 extends FrameLayout implements r18, c6c {
    public boolean H;
    public Long I;
    public boolean J;
    public Drawable K;
    public boolean a;
    public final int b;
    public final TextView c;
    public final TextView d;
    public final xf0 e;
    public final ub9 f;
    public final TextView h;
    public final d09 n;
    public AnimatorSet r;
    public TLRPC.StickerSetCovered s;
    public boolean w;
    public boolean x;
    public boolean y;

    public of4(Context context, f6c f6cVar) {
        super(context);
        int i;
        int i2;
        float f;
        float f2;
        int i3;
        int i4;
        float f3;
        float f4;
        float f5;
        float f6;
        this.a = j6c.I.o();
        this.b = ztc.w0;
        TextView textView = new TextView(context);
        this.c = textView;
        m7c.X(textView, j6c.A6, null);
        wz8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        if (on6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i);
        boolean z = on6.a0;
        if (z) {
            i2 = 5;
            f = 22.0f;
        } else {
            i2 = 3;
            f = 71.0f;
        }
        if (z) {
            f2 = 71.0f;
        } else {
            f2 = 22.0f;
        }
        addView(textView, zdf.d(-2, -2.0f, i2, f, 10.0f, f2, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        m7c.X(textView2, j6c.t6, null);
        wz8.x(textView2, 1, 13.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        if (on6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView2.setGravity(i3);
        boolean z2 = on6.a0;
        if (z2) {
            f3 = 100.0f;
            i4 = 5;
        } else {
            i4 = 3;
            f3 = 71.0f;
        }
        if (z2) {
            f4 = 71.0f;
        } else {
            f4 = 100.0f;
        }
        addView(textView2, zdf.d(-2, -2.0f, i4, f3, 35.0f, f4, 0.0f));
        xf0 xf0Var = new xf0(context);
        this.e = xf0Var;
        xf0Var.setAspectFit(true);
        xf0Var.setLayerNum(1);
        boolean z3 = on6.a0;
        int i5 = (z3 ? 5 : 3) | 48;
        if (z3) {
            f5 = 0.0f;
        } else {
            f5 = 12.0f;
        }
        if (z3) {
            f6 = 12.0f;
        } else {
            f6 = 0.0f;
        }
        addView(xf0Var, zdf.d(48, 48.0f, i5, f5, 8.0f, f6, 0.0f));
        ub9 ub9Var = new ub9(context);
        this.f = ub9Var;
        ub9Var.setText(on6.M0(2131754479, null));
        m7c.X(ub9Var, j6c.Bi, null);
        addView(ub9Var, zdf.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.h = textView3;
        textView3.setGravity(17);
        nk4.w(textView3, j6c.Ai, null, 1, 14.0f);
        textView3.setText(on6.M0(2131744379, null));
        addView(textView3, zdf.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
        d09 d09Var = new d09(cm.M(4.0f), f6cVar, context, false);
        this.n = d09Var;
        d09Var.setIcon(2131624326);
        d09Var.b(on6.M0(2131743398, null), new p20(this, (byte) 5), false);
        d09Var.setVisibility(8);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) d09Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = cm.M(1.0f);
            marginLayoutParams.topMargin = cm.M(1.0f);
            int M = cm.M(20.0f);
            marginLayoutParams.height = M;
            marginLayoutParams.width = M;
            ((ViewGroup.MarginLayoutParams) d09Var.getTextView().getLayoutParams()).leftMargin = cm.M(3.0f);
            d09Var.getChildAt(0).setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
        } catch (Exception unused) {
        }
        addView(this.n, zdf.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 10.0f, 0.0f));
        updateColors();
    }

    public final void a(TLRPC.StickerSetCovered stickerSetCovered, boolean z, boolean z2, boolean z3) {
        String str;
        TLRPC.Document document;
        TLRPC.Document document2;
        TLRPC.StickerSetCovered stickerSetCovered2;
        boolean z4;
        boolean z5;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        qy5 k;
        TLRPC.StickerSet stickerSet;
        ArrayList<TLRPC.Document> arrayList;
        AnimatorSet animatorSet = this.r;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.r = null;
        }
        this.y = z;
        this.s = stickerSetCovered;
        setWillNotDraw(!z);
        String str2 = this.s.set.title;
        TextView textView = this.c;
        textView.setText(str2);
        textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        TLRPC.StickerSet stickerSet2 = stickerSetCovered.set;
        if (stickerSet2.emojis) {
            str = "EmojiCount";
        } else {
            str = "Stickers";
        }
        this.d.setText(on6.G(stickerSet2.count, str, new Object[0]));
        boolean z6 = stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered;
        int i = this.b;
        if (z6 && (stickerSet = stickerSetCovered.set) != null) {
            this.I = Long.valueOf(stickerSet.id);
            if (!this.H) {
                v18.f(i).b(this, v18.D0);
                this.H = true;
            }
            TLRPC.TL_messages_stickerSet m0 = l47.d0(i).m0(l47.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), false, false, null);
            if (m0 != null && (arrayList = m0.documents) != null && !arrayList.isEmpty()) {
                document = m0.documents.get(0);
                int i2 = 0;
                while (true) {
                    if (i2 >= m0.documents.size()) {
                        break;
                    } else if (m0.documents.get(i2).id == stickerSetCovered.set.thumb_document_id) {
                        document = m0.documents.get(i2);
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            document = null;
        } else {
            document = stickerSetCovered.cover;
            if (document == null) {
                if (!stickerSetCovered.covers.isEmpty()) {
                    document = stickerSetCovered.covers.get(0);
                    if (stickerSetCovered.set != null) {
                        for (int i3 = 0; i3 < stickerSetCovered.covers.size(); i3++) {
                            if (stickerSetCovered.covers.get(i3).id == stickerSetCovered.set.thumb_document_id) {
                                document2 = stickerSetCovered.covers.get(i3);
                                document = document2;
                                break;
                            }
                        }
                    }
                } else {
                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                        TLRPC.TL_stickerSetFullCovered tL_stickerSetFullCovered = (TLRPC.TL_stickerSetFullCovered) stickerSetCovered;
                        if (!tL_stickerSetFullCovered.documents.isEmpty()) {
                            ArrayList<TLRPC.Document> arrayList2 = tL_stickerSetFullCovered.documents;
                            document = arrayList2.get(0);
                            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                                if (arrayList2.get(i4).id == stickerSetCovered.set.thumb_document_id) {
                                    document2 = arrayList2.get(i4);
                                    document = document2;
                                    break;
                                }
                            }
                        }
                    }
                    document = null;
                }
            }
        }
        xf0 xf0Var = this.e;
        if (document != null) {
            if (ug7.p(document)) {
                TLObject x = kj4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
                if (x == null) {
                    x = document;
                }
                oyb d = av3.d(stickerSetCovered.set.thumbs, j6c.U6, 1.0f, false);
                boolean z7 = x instanceof TLRPC.Document;
                if (z7) {
                    k = qy5.c(kj4.x(document.thumbs, 90, false, null, false), document);
                } else {
                    k = qy5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
                }
                qy5 qy5Var = k;
                if (z7 && (ug7.P2(document, true) || ug7.S4(document))) {
                    if (d != null) {
                        xf0Var.q(qy5.b(document), "50_50", d, stickerSetCovered);
                    } else {
                        xf0Var.j(qy5.b(document), "50_50", qy5Var, null, 0, stickerSetCovered);
                    }
                } else if (qy5Var != null && qy5Var.p == 1) {
                    xf0Var.o(qy5Var, "50_50", "tgs", d, stickerSetCovered);
                } else {
                    xf0Var.o(qy5Var, "50_50", "webp", d, stickerSetCovered);
                }
            } else {
                TLRPC.PhotoSize x2 = kj4.x(document.thumbs, 90, false, null, false);
                if (x2 != null) {
                    xf0Var.o(qy5.c(x2, document), "50_50", "webp", null, stickerSetCovered);
                } else {
                    xf0Var.o(qy5.b(document), "50_50", "webp", null, stickerSetCovered);
                }
            }
            stickerSetCovered2 = stickerSetCovered;
        } else {
            stickerSetCovered2 = stickerSetCovered;
            xf0Var.o(null, null, "webp", null, stickerSetCovered2);
        }
        ub9 ub9Var = this.f;
        ub9Var.setVisibility(0);
        this.J = z2;
        if (!z2 && !l47.d0(i).D0(stickerSetCovered2.set.id, true)) {
            z4 = false;
        } else {
            z4 = true;
        }
        this.w = z4;
        if (!ztc.h(i).p() && ug7.Y3(stickerSetCovered2)) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.x = z5;
        d09 d09Var = this.n;
        TextView textView2 = this.h;
        if (z3) {
            if (z5) {
                d09Var.setVisibility(0);
                textView2.setVisibility(0);
                ub9Var.setVisibility(0);
            } else {
                d09Var.setVisibility(0);
                if (this.w) {
                    textView2.setVisibility(0);
                } else {
                    ub9Var.setVisibility(0);
                }
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.r = animatorSet2;
            animatorSet2.setDuration(250L);
            AnimatorSet animatorSet3 = this.r;
            if (this.w && !this.x) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            float[] fArr = {f};
            Property property = View.ALPHA;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView2, property, fArr);
            if (this.w && !this.x) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            float[] fArr2 = {f2};
            Property property2 = View.SCALE_X;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView2, property2, fArr2);
            if (this.w && !this.x) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            float[] fArr3 = {f3};
            Property property3 = View.SCALE_Y;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textView2, property3, fArr3);
            if (!this.w && !this.x) {
                f4 = 1.0f;
            } else {
                f4 = 0.0f;
            }
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(ub9Var, property, f4);
            if (!this.w && !this.x) {
                f5 = 1.0f;
            } else {
                f5 = 0.0f;
            }
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(ub9Var, property2, f5);
            if (!this.x) {
                f6 = 0.0f;
            } else {
                f6 = 1.0f;
            }
            ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(d09Var, property3, f6);
            if (!this.x) {
                f7 = 0.0f;
            } else {
                f7 = 1.0f;
            }
            ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(d09Var, property2, f7);
            if (!this.x) {
                f8 = 0.0f;
            } else {
                f8 = 1.0f;
            }
            animatorSet3.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ObjectAnimator.ofFloat(d09Var, property3, f8));
            this.r.addListener(new mf4(this));
            this.r.setInterpolator(new OvershootInterpolator(1.02f));
            this.r.start();
        } else if (z5) {
            d09Var.setVisibility(0);
            d09Var.setAlpha(1.0f);
            d09Var.setScaleX(1.0f);
            d09Var.setScaleY(1.0f);
            ub9Var.setVisibility(4);
            ub9Var.setAlpha(0.0f);
            ub9Var.setScaleX(0.0f);
            ub9Var.setScaleY(0.0f);
            textView2.setVisibility(4);
            textView2.setAlpha(0.0f);
            textView2.setScaleX(0.0f);
            textView2.setScaleY(0.0f);
        } else {
            d09Var.setVisibility(8);
            d09Var.setAlpha(0.0f);
            d09Var.setScaleX(0.0f);
            d09Var.setScaleY(0.0f);
            if (this.w) {
                textView2.setVisibility(0);
                textView2.setAlpha(1.0f);
                textView2.setScaleX(1.0f);
                textView2.setScaleY(1.0f);
                ub9Var.setVisibility(4);
                ub9Var.setAlpha(0.0f);
                ub9Var.setScaleX(0.0f);
                ub9Var.setScaleY(0.0f);
                return;
            }
            ub9Var.setVisibility(0);
            ub9Var.setAlpha(1.0f);
            ub9Var.setScaleX(1.0f);
            ub9Var.setScaleY(1.0f);
            textView2.setVisibility(4);
            textView2.setAlpha(0.0f);
            textView2.setScaleX(0.0f);
            textView2.setScaleY(0.0f);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.wi));
        hashSet.add(Integer.valueOf(j6c.xi));
        hashSet.add(Integer.valueOf(j6c.X6));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.D0) {
            long longValue = ((Long) objArr[0]).longValue();
            Long l = this.I;
            if (l != null && l.longValue() == longValue) {
                this.I = null;
                TLRPC.TL_stickerSetNoCovered tL_stickerSetNoCovered = new TLRPC.TL_stickerSetNoCovered();
                tL_stickerSetNoCovered.set = ((TLRPC.TL_messages_stickerSet) objArr[1]).set;
                a(tL_stickerSetNoCovered, this.y, this.J, true);
            }
        }
    }

    public xf0 getImageView() {
        return this.e;
    }

    public TLRPC.StickerSetCovered getStickerSet() {
        return this.s;
    }

    public TextView getTextView() {
        return this.c;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.H) {
            v18.f(this.b).n(this, v18.D0);
            this.H = false;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.y) {
            if (on6.a0) {
                M = 0.0f;
            } else {
                M = cm.M(71.0f);
            }
            float f = M;
            float height = getHeight() - 1;
            int width = getWidth();
            if (on6.a0) {
                i = cm.M(71.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, height, width - i, getHeight() - 1, j6c.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(64.0f) + (this.y ? 1 : 0), 1073741824));
        int measuredWidth = this.f.getMeasuredWidth();
        TextView textView = this.h;
        int measuredWidth2 = textView.getMeasuredWidth();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
        if (measuredWidth2 < measuredWidth) {
            layoutParams.rightMargin = wz8.g(measuredWidth, measuredWidth2, 2, cm.M(14.0f));
        } else {
            layoutParams.rightMargin = cm.M(14.0f);
        }
        measureChildWithMargins(this.c, i, measuredWidth, i2, 0);
    }

    public void setAddOnClickListener(View.OnClickListener onClickListener) {
        this.f.setOnClickListener(onClickListener);
        this.h.setOnClickListener(onClickListener);
    }

    @Override
    public final void updateColors() {
        ub9 ub9Var = this.f;
        if (ub9Var != null) {
            ub9Var.setProgressColor(j6c.v0(null, j6c.wi, false));
            try {
                Drawable background = ub9Var.getBackground();
                if (background != null && background == this.K && (background instanceof RippleDrawable)) {
                    RippleDrawable rippleDrawable = (RippleDrawable) background;
                    if (rippleDrawable.getNumberOfLayers() > 0 && rippleDrawable.getId(0) != 16908334 && (rippleDrawable.getDrawable(0) instanceof ShapeDrawable)) {
                        int v0 = j6c.v0(null, j6c.xi, false);
                        ShapeDrawable shapeDrawable = (ShapeDrawable) rippleDrawable.getDrawable(0);
                        if (shapeDrawable.getPaint().getColor() == v0 && this.a == j6c.I.o()) {
                            return;
                        }
                        this.a = j6c.I.o();
                        shapeDrawable.getPaint().setColor(v0);
                        rippleDrawable.setColor(ColorStateList.valueOf(b6c.b(v0)));
                        rippleDrawable.invalidateSelf();
                        return;
                    }
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
            int v02 = j6c.v0(null, j6c.xi, false);
            j6c.v0(null, j6c.zi, false);
            ub9Var.setBackground(b6c.e(v02, 14.0f));
            this.K = ub9Var.getBackground();
        }
    }
}
