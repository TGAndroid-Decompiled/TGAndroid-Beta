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
public final class uc4 extends FrameLayout implements uv7, tie {
    public boolean H;
    public Long I;
    public boolean J;
    public Drawable K;
    public boolean a;
    public final int b;
    public final TextView c;
    public final TextView d;
    public final cg0 e;
    public final l49 f;
    public final TextView h;
    public final ct8 n;
    public AnimatorSet r;
    public rrc s;
    public boolean w;
    public boolean x;
    public boolean y;

    public uc4(Context context, wie wieVar) {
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
        this.a = aje.I.o();
        this.b = b6f.w0;
        TextView textView = new TextView(context);
        this.c = textView;
        cke.X(textView, aje.A6, null);
        vs8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        if (ki6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i);
        boolean z = ki6.a0;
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
        addView(textView, nqh.d(-2, -2.0f, i2, f, 10.0f, f2, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        cke.X(textView2, aje.t6, null);
        vs8.x(textView2, 1, 13.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        if (ki6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView2.setGravity(i3);
        boolean z2 = ki6.a0;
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
        addView(textView2, nqh.d(-2, -2.0f, i4, f3, 35.0f, f4, 0.0f));
        cg0 cg0Var = new cg0(context);
        this.e = cg0Var;
        cg0Var.setAspectFit(true);
        cg0Var.setLayerNum(1);
        boolean z3 = ki6.a0;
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
        addView(cg0Var, nqh.d(48, 48.0f, i5, f5, 8.0f, f6, 0.0f));
        l49 l49Var = new l49(context);
        this.f = l49Var;
        l49Var.setText(ki6.M0(2131754479, null));
        cke.X(l49Var, aje.Bi, null);
        addView(l49Var, nqh.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.h = textView3;
        textView3.setGravity(17);
        rh4.w(textView3, aje.Ai, null, 1, 14.0f);
        textView3.setText(ki6.M0(2131744308, null));
        addView(textView3, nqh.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
        ct8 ct8Var = new ct8(nm.M(4.0f), wieVar, context, false);
        this.n = ct8Var;
        ct8Var.setIcon(2131624327);
        ct8Var.b(ki6.M0(2131743325, null), new z20(this, (byte) 5), false);
        ct8Var.setVisibility(8);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ct8Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = nm.M(1.0f);
            marginLayoutParams.topMargin = nm.M(1.0f);
            int M = nm.M(20.0f);
            marginLayoutParams.height = M;
            marginLayoutParams.width = M;
            ((ViewGroup.MarginLayoutParams) ct8Var.getTextView().getLayoutParams()).leftMargin = nm.M(3.0f);
            ct8Var.getChildAt(0).setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        } catch (Exception unused) {
        }
        addView(this.n, nqh.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 10.0f, 0.0f));
        updateColors();
    }

    public final void a(rrc rrcVar, boolean z, boolean z2, boolean z3) {
        String str;
        TLRPC.Document document;
        TLRPC.Document document2;
        rrc rrcVar2;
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
        yt5 k;
        TLRPC.StickerSet stickerSet;
        ArrayList<TLRPC.Document> arrayList;
        AnimatorSet animatorSet = this.r;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.r = null;
        }
        this.y = z;
        this.s = rrcVar;
        setWillNotDraw(!z);
        String str2 = this.s.set.title;
        TextView textView = this.c;
        textView.setText(str2);
        textView.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        TLRPC.StickerSet stickerSet2 = rrcVar.set;
        if (stickerSet2.emojis) {
            str = "EmojiCount";
        } else {
            str = "Stickers";
        }
        this.d.setText(ki6.G(stickerSet2.count, str, new Object[0]));
        boolean z6 = rrcVar instanceof vrc;
        int i = this.b;
        if (z6 && (stickerSet = rrcVar.set) != null) {
            this.I = Long.valueOf(stickerSet.id);
            if (!this.H) {
                yv7.f(i).b(this, yv7.D0);
                this.H = true;
            }
            TLRPC.TL_messages_stickerSet n0 = sy6.e0(i).n0(sy6.c0(rrcVar.set), Integer.valueOf(rrcVar.set.hash), false, false, null);
            if (n0 != null && (arrayList = n0.documents) != null && !arrayList.isEmpty()) {
                document = n0.documents.get(0);
                int i2 = 0;
                while (true) {
                    if (i2 >= n0.documents.size()) {
                        break;
                    } else if (n0.documents.get(i2).id == rrcVar.set.thumb_document_id) {
                        document = n0.documents.get(i2);
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            document = null;
        } else {
            document = rrcVar.cover;
            if (document == null) {
                if (!rrcVar.covers.isEmpty()) {
                    document = rrcVar.covers.get(0);
                    if (rrcVar.set != null) {
                        for (int i3 = 0; i3 < rrcVar.covers.size(); i3++) {
                            if (rrcVar.covers.get(i3).id == rrcVar.set.thumb_document_id) {
                                document2 = rrcVar.covers.get(i3);
                                document = document2;
                                break;
                            }
                        }
                    }
                } else {
                    if (rrcVar instanceof trc) {
                        trc trcVar = (trc) rrcVar;
                        if (!trcVar.documents.isEmpty()) {
                            ArrayList<TLRPC.Document> arrayList2 = trcVar.documents;
                            document = arrayList2.get(0);
                            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                                if (arrayList2.get(i4).id == rrcVar.set.thumb_document_id) {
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
        cg0 cg0Var = this.e;
        if (document != null) {
            if (xa7.p(document)) {
                TLObject y = og4.y(rrcVar.set.thumbs, 90, false, null, false);
                if (y == null) {
                    y = document;
                }
                lob d = at3.d(rrcVar.set.thumbs, aje.U6, 1.0f, false);
                boolean z7 = y instanceof TLRPC.Document;
                if (z7) {
                    k = yt5.c(og4.y(document.thumbs, 90, false, null, false), document);
                } else {
                    k = yt5.k((TLRPC.PhotoSize) y, document, rrcVar.set.thumb_version);
                }
                yt5 yt5Var = k;
                if (z7 && (xa7.V2(document, true) || xa7.a5(document))) {
                    if (d != null) {
                        cg0Var.q(yt5.b(document), "50_50", d, rrcVar);
                    } else {
                        cg0Var.i(yt5.b(document), "50_50", yt5Var, null, 0, rrcVar);
                    }
                } else if (yt5Var != null && yt5Var.p == 1) {
                    cg0Var.o(yt5Var, "50_50", "tgs", d, rrcVar);
                } else {
                    cg0Var.o(yt5Var, "50_50", "webp", d, rrcVar);
                }
            } else {
                TLRPC.PhotoSize y2 = og4.y(document.thumbs, 90, false, null, false);
                if (y2 != null) {
                    cg0Var.o(yt5.c(y2, document), "50_50", "webp", null, rrcVar);
                } else {
                    cg0Var.o(yt5.b(document), "50_50", "webp", null, rrcVar);
                }
            }
            rrcVar2 = rrcVar;
        } else {
            rrcVar2 = rrcVar;
            cg0Var.o(null, null, "webp", null, rrcVar2);
        }
        l49 l49Var = this.f;
        l49Var.setVisibility(0);
        this.J = z2;
        if (!z2 && !sy6.e0(i).E0(rrcVar2.set.id, true)) {
            z4 = false;
        } else {
            z4 = true;
        }
        this.w = z4;
        if (!b6f.h(i).p() && xa7.g4(rrcVar2)) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.x = z5;
        ct8 ct8Var = this.n;
        TextView textView2 = this.h;
        if (z3) {
            if (z5) {
                ct8Var.setVisibility(0);
                textView2.setVisibility(0);
                l49Var.setVisibility(0);
            } else {
                ct8Var.setVisibility(0);
                if (this.w) {
                    textView2.setVisibility(0);
                } else {
                    l49Var.setVisibility(0);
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
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(l49Var, property, f4);
            if (!this.w && !this.x) {
                f5 = 1.0f;
            } else {
                f5 = 0.0f;
            }
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(l49Var, property2, f5);
            if (!this.x) {
                f6 = 0.0f;
            } else {
                f6 = 1.0f;
            }
            ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(ct8Var, property3, f6);
            if (!this.x) {
                f7 = 0.0f;
            } else {
                f7 = 1.0f;
            }
            ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(ct8Var, property2, f7);
            if (!this.x) {
                f8 = 0.0f;
            } else {
                f8 = 1.0f;
            }
            animatorSet3.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ObjectAnimator.ofFloat(ct8Var, property3, f8));
            this.r.addListener(new ch2(this, (byte) 24));
            this.r.setInterpolator(new OvershootInterpolator(1.02f));
            this.r.start();
        } else if (z5) {
            ct8Var.setVisibility(0);
            ct8Var.setAlpha(1.0f);
            ct8Var.setScaleX(1.0f);
            ct8Var.setScaleY(1.0f);
            l49Var.setVisibility(4);
            l49Var.setAlpha(0.0f);
            l49Var.setScaleX(0.0f);
            l49Var.setScaleY(0.0f);
            textView2.setVisibility(4);
            textView2.setAlpha(0.0f);
            textView2.setScaleX(0.0f);
            textView2.setScaleY(0.0f);
        } else {
            ct8Var.setVisibility(8);
            ct8Var.setAlpha(0.0f);
            ct8Var.setScaleX(0.0f);
            ct8Var.setScaleY(0.0f);
            if (this.w) {
                textView2.setVisibility(0);
                textView2.setAlpha(1.0f);
                textView2.setScaleX(1.0f);
                textView2.setScaleY(1.0f);
                l49Var.setVisibility(4);
                l49Var.setAlpha(0.0f);
                l49Var.setScaleX(0.0f);
                l49Var.setScaleY(0.0f);
                return;
            }
            l49Var.setVisibility(0);
            l49Var.setAlpha(1.0f);
            l49Var.setScaleX(1.0f);
            l49Var.setScaleY(1.0f);
            textView2.setVisibility(4);
            textView2.setAlpha(0.0f);
            textView2.setScaleX(0.0f);
            textView2.setScaleY(0.0f);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.wi));
        hashSet.add(Integer.valueOf(aje.xi));
        hashSet.add(Integer.valueOf(aje.X6));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.D0) {
            long longValue = ((Long) objArr[0]).longValue();
            Long l = this.I;
            if (l != null && l.longValue() == longValue) {
                this.I = null;
                rrc rrcVar = new rrc();
                rrcVar.set = ((TLRPC.TL_messages_stickerSet) objArr[1]).set;
                a(rrcVar, this.y, this.J, true);
            }
        }
    }

    public cg0 getImageView() {
        return this.e;
    }

    public rrc getStickerSet() {
        return this.s;
    }

    public TextView getTextView() {
        return this.c;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.H) {
            yv7.f(this.b).n(this, yv7.D0);
            this.H = false;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.y) {
            if (ki6.a0) {
                M = 0.0f;
            } else {
                M = nm.M(71.0f);
            }
            float f = M;
            float height = getHeight() - 1;
            int width = getWidth();
            if (ki6.a0) {
                i = nm.M(71.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, height, width - i, getHeight() - 1, aje.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(64.0f) + (this.y ? 1 : 0), 1073741824));
        int measuredWidth = this.f.getMeasuredWidth();
        TextView textView = this.h;
        int measuredWidth2 = textView.getMeasuredWidth();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
        if (measuredWidth2 < measuredWidth) {
            layoutParams.rightMargin = vs8.h(measuredWidth, measuredWidth2, 2, nm.M(14.0f));
        } else {
            layoutParams.rightMargin = nm.M(14.0f);
        }
        measureChildWithMargins(this.c, i, measuredWidth, i2, 0);
    }

    public void setAddOnClickListener(View.OnClickListener onClickListener) {
        this.f.setOnClickListener(onClickListener);
        this.h.setOnClickListener(onClickListener);
    }

    @Override
    public final void updateColors() {
        l49 l49Var = this.f;
        if (l49Var != null) {
            l49Var.setProgressColor(aje.v0(null, aje.wi, false));
            try {
                Drawable background = l49Var.getBackground();
                if (background != null && background == this.K && (background instanceof RippleDrawable)) {
                    RippleDrawable rippleDrawable = (RippleDrawable) background;
                    if (rippleDrawable.getNumberOfLayers() > 0 && rippleDrawable.getId(0) != 16908334 && (rippleDrawable.getDrawable(0) instanceof ShapeDrawable)) {
                        int v0 = aje.v0(null, aje.xi, false);
                        ShapeDrawable shapeDrawable = (ShapeDrawable) rippleDrawable.getDrawable(0);
                        if (shapeDrawable.getPaint().getColor() == v0 && this.a == aje.I.o()) {
                            return;
                        }
                        this.a = aje.I.o();
                        shapeDrawable.getPaint().setColor(v0);
                        rippleDrawable.setColor(ColorStateList.valueOf(sie.b(v0)));
                        rippleDrawable.invalidateSelf();
                        return;
                    }
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
            int v02 = aje.v0(null, aje.xi, false);
            aje.v0(null, aje.zi, false);
            l49Var.setBackground(sie.e(v02, 14.0f));
            this.K = l49Var.getBackground();
        }
    }
}
