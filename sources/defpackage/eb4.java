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
public final class eb4 extends FrameLayout implements as7, ptb {
    public boolean E;
    public Long F;
    public boolean G;
    public Drawable H;
    public boolean a;
    public final int b;
    public final TextView c;
    public final TextView d;
    public final af0 e;
    public final e19 f;
    public final TextView h;
    public final up8 n;
    public AnimatorSet r;
    public TLRPC.StickerSetCovered s;
    public boolean w;
    public boolean x;
    public boolean y;

    public eb4(Context context, stb stbVar) {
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
        this.a = xtb.I.o();
        this.b = ygc.t0;
        TextView textView = new TextView(context);
        this.c = textView;
        vub.X(textView, xtb.G6, null);
        op8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        if (pf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i);
        boolean z = pf6.a0;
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
        addView(textView, tye.d(-2, -2.0f, i2, f, 10.0f, f2, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        vub.X(textView2, xtb.z6, null);
        op8.w(textView2, 1, 13.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        if (pf6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView2.setGravity(i3);
        boolean z2 = pf6.a0;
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
        addView(textView2, tye.d(-2, -2.0f, i4, f3, 35.0f, f4, 0.0f));
        af0 af0Var = new af0(context);
        this.e = af0Var;
        af0Var.setAspectFit(true);
        af0Var.setLayerNum(1);
        boolean z3 = pf6.a0;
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
        addView(af0Var, tye.d(48, 48.0f, i5, f5, 8.0f, f6, 0.0f));
        e19 e19Var = new e19(context);
        this.f = e19Var;
        e19Var.setText(pf6.M0(2131754479, null));
        vub.X(e19Var, xtb.Ji, null);
        addView(e19Var, tye.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.h = textView3;
        textView3.setGravity(17);
        jg4.w(textView3, xtb.Ii, null, 1, 14.0f);
        textView3.setText(pf6.M0(2131744498, null));
        addView(textView3, tye.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
        up8 up8Var = new up8(ol.M(4.0f), stbVar, context, false);
        this.n = up8Var;
        up8Var.setIcon(2131624312);
        up8Var.b(pf6.M0(2131743517, null), new v10(this, (byte) 5), false);
        up8Var.setVisibility(8);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) up8Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = ol.M(1.0f);
            marginLayoutParams.topMargin = ol.M(1.0f);
            int M = ol.M(20.0f);
            marginLayoutParams.height = M;
            marginLayoutParams.width = M;
            ((ViewGroup.MarginLayoutParams) up8Var.getTextView().getLayoutParams()).leftMargin = ol.M(3.0f);
            up8Var.getChildAt(0).setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        } catch (Exception unused) {
        }
        addView(this.n, tye.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 10.0f, 0.0f));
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
        dr5 k;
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
        this.d.setText(pf6.G(stickerSet2.count, str, new Object[0]));
        boolean z6 = stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered;
        int i = this.b;
        if (z6 && (stickerSet = stickerSetCovered.set) != null) {
            this.F = Long.valueOf(stickerSet.id);
            if (!this.E) {
                es7.f(i).b(this, es7.B0);
                this.E = true;
            }
            TLRPC.TL_messages_stickerSet m0 = hw6.d0(i).m0(hw6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), false, false, null);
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
        af0 af0Var = this.e;
        if (document != null) {
            if (t87.p(document)) {
                TLObject x = qe4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
                if (x == null) {
                    x = document;
                }
                cmb d = mr3.d(stickerSetCovered.set.thumbs, xtb.a7, 1.0f, false);
                boolean z7 = x instanceof TLRPC.Document;
                if (z7) {
                    k = dr5.c(qe4.x(document.thumbs, 90, false, null, false), document);
                } else {
                    k = dr5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
                }
                dr5 dr5Var = k;
                if (z7 && (t87.K2(document, true) || t87.M4(document))) {
                    if (d != null) {
                        af0Var.q(dr5.b(document), "50_50", d, stickerSetCovered);
                    } else {
                        af0Var.j(dr5.b(document), "50_50", dr5Var, null, 0, stickerSetCovered);
                    }
                } else if (dr5Var != null && dr5Var.p == 1) {
                    af0Var.o(dr5Var, "50_50", "tgs", d, stickerSetCovered);
                } else {
                    af0Var.o(dr5Var, "50_50", "webp", d, stickerSetCovered);
                }
            } else {
                TLRPC.PhotoSize x2 = qe4.x(document.thumbs, 90, false, null, false);
                if (x2 != null) {
                    af0Var.o(dr5.c(x2, document), "50_50", "webp", null, stickerSetCovered);
                } else {
                    af0Var.o(dr5.b(document), "50_50", "webp", null, stickerSetCovered);
                }
            }
            stickerSetCovered2 = stickerSetCovered;
        } else {
            stickerSetCovered2 = stickerSetCovered;
            af0Var.o(null, null, "webp", null, stickerSetCovered2);
        }
        e19 e19Var = this.f;
        e19Var.setVisibility(0);
        this.G = z2;
        if (!z2 && !hw6.d0(i).D0(stickerSetCovered2.set.id, true)) {
            z4 = false;
        } else {
            z4 = true;
        }
        this.w = z4;
        if (!ygc.h(i).p() && t87.T3(stickerSetCovered2)) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.x = z5;
        up8 up8Var = this.n;
        TextView textView2 = this.h;
        if (z3) {
            if (z5) {
                up8Var.setVisibility(0);
                textView2.setVisibility(0);
                e19Var.setVisibility(0);
            } else {
                up8Var.setVisibility(0);
                if (this.w) {
                    textView2.setVisibility(0);
                } else {
                    e19Var.setVisibility(0);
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
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(e19Var, property, f4);
            if (!this.w && !this.x) {
                f5 = 1.0f;
            } else {
                f5 = 0.0f;
            }
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(e19Var, property2, f5);
            if (!this.x) {
                f6 = 0.0f;
            } else {
                f6 = 1.0f;
            }
            ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(up8Var, property3, f6);
            if (!this.x) {
                f7 = 0.0f;
            } else {
                f7 = 1.0f;
            }
            ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(up8Var, property2, f7);
            if (!this.x) {
                f8 = 0.0f;
            } else {
                f8 = 1.0f;
            }
            animatorSet3.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ObjectAnimator.ofFloat(up8Var, property3, f8));
            this.r.addListener(new cb4(this));
            this.r.setInterpolator(new OvershootInterpolator(1.02f));
            this.r.start();
        } else if (z5) {
            up8Var.setVisibility(0);
            up8Var.setAlpha(1.0f);
            up8Var.setScaleX(1.0f);
            up8Var.setScaleY(1.0f);
            e19Var.setVisibility(4);
            e19Var.setAlpha(0.0f);
            e19Var.setScaleX(0.0f);
            e19Var.setScaleY(0.0f);
            textView2.setVisibility(4);
            textView2.setAlpha(0.0f);
            textView2.setScaleX(0.0f);
            textView2.setScaleY(0.0f);
        } else {
            up8Var.setVisibility(8);
            up8Var.setAlpha(0.0f);
            up8Var.setScaleX(0.0f);
            up8Var.setScaleY(0.0f);
            if (this.w) {
                textView2.setVisibility(0);
                textView2.setAlpha(1.0f);
                textView2.setScaleX(1.0f);
                textView2.setScaleY(1.0f);
                e19Var.setVisibility(4);
                e19Var.setAlpha(0.0f);
                e19Var.setScaleX(0.0f);
                e19Var.setScaleY(0.0f);
                return;
            }
            e19Var.setVisibility(0);
            e19Var.setAlpha(1.0f);
            e19Var.setScaleX(1.0f);
            e19Var.setScaleY(1.0f);
            textView2.setVisibility(4);
            textView2.setAlpha(0.0f);
            textView2.setScaleX(0.0f);
            textView2.setScaleY(0.0f);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.Ei));
        hashSet.add(Integer.valueOf(xtb.Fi));
        hashSet.add(Integer.valueOf(xtb.d7));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.B0) {
            long longValue = ((Long) objArr[0]).longValue();
            Long l = this.F;
            if (l != null && l.longValue() == longValue) {
                this.F = null;
                TLRPC.TL_stickerSetNoCovered tL_stickerSetNoCovered = new TLRPC.TL_stickerSetNoCovered();
                tL_stickerSetNoCovered.set = ((TLRPC.TL_messages_stickerSet) objArr[1]).set;
                a(tL_stickerSetNoCovered, this.y, this.G, true);
            }
        }
    }

    public af0 getImageView() {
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
        if (this.E) {
            es7.f(this.b).n(this, es7.B0);
            this.E = false;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.y) {
            if (pf6.a0) {
                M = 0.0f;
            } else {
                M = ol.M(71.0f);
            }
            float f = M;
            float height = getHeight() - 1;
            int width = getWidth();
            if (pf6.a0) {
                i = ol.M(71.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, height, width - i, getHeight() - 1, xtb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(64.0f) + (this.y ? 1 : 0), 1073741824));
        int measuredWidth = this.f.getMeasuredWidth();
        TextView textView = this.h;
        int measuredWidth2 = textView.getMeasuredWidth();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
        if (measuredWidth2 < measuredWidth) {
            layoutParams.rightMargin = op8.g(measuredWidth, measuredWidth2, 2, ol.M(14.0f));
        } else {
            layoutParams.rightMargin = ol.M(14.0f);
        }
        measureChildWithMargins(this.c, i, measuredWidth, i2, 0);
    }

    public void setAddOnClickListener(View.OnClickListener onClickListener) {
        this.f.setOnClickListener(onClickListener);
        this.h.setOnClickListener(onClickListener);
    }

    @Override
    public final void updateColors() {
        e19 e19Var = this.f;
        if (e19Var != null) {
            e19Var.setProgressColor(xtb.w0(null, xtb.Ei, false));
            try {
                Drawable background = e19Var.getBackground();
                if (background != null && background == this.H && (background instanceof RippleDrawable)) {
                    RippleDrawable rippleDrawable = (RippleDrawable) background;
                    if (rippleDrawable.getNumberOfLayers() > 0 && rippleDrawable.getId(0) != 16908334 && (rippleDrawable.getDrawable(0) instanceof ShapeDrawable)) {
                        int w0 = xtb.w0(null, xtb.Fi, false);
                        ShapeDrawable shapeDrawable = (ShapeDrawable) rippleDrawable.getDrawable(0);
                        if (shapeDrawable.getPaint().getColor() == w0 && this.a == xtb.I.o()) {
                            return;
                        }
                        this.a = xtb.I.o();
                        shapeDrawable.getPaint().setColor(w0);
                        rippleDrawable.setColor(ColorStateList.valueOf(otb.b(w0)));
                        rippleDrawable.invalidateSelf();
                        return;
                    }
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
            int w02 = xtb.w0(null, xtb.Fi, false);
            xtb.w0(null, xtb.Hi, false);
            e19Var.setBackground(otb.e(w02, 14.0f));
            this.H = e19Var.getBackground();
        }
    }
}
