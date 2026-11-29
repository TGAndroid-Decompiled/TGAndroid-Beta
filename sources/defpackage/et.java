package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class et extends FrameLayout implements Checkable {
    public final boolean a;
    public final TextView b;
    public final TextView c;
    public final df0 d;
    public final jy8 e;
    public final jy8 f;
    public boolean h;
    public Button n;
    public AnimatorSet r;
    public TLRPC.StickerSetCovered s;
    public dt w;
    public boolean x;

    public et(Context context, boolean z) {
        super(context);
        this.a = z;
        if (z) {
            jy8 jy8Var = new jy8(context);
            this.f = jy8Var;
            this.n = jy8Var;
            jy8Var.setText(nd6.M0(2131754479, null));
            asb.X(jy8Var, brb.Ji, null);
            jy8Var.setProgressColor(brb.w0(null, brb.Ei, false));
            int i = brb.Fi;
            int w0 = brb.w0(null, i, false);
            brb.w0(null, brb.Hi, false);
            jy8Var.setBackground(sqb.e(w0, 14.0f));
            Drawable background = jy8Var.getBackground();
            wrb M = asb.M(i);
            jy8Var.setBackground(background);
            asb.j(jy8Var, background, M, null, null);
            addView(jy8Var, dve.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            int L = hm.L(60.0f);
            jy8 jy8Var2 = new jy8(context);
            this.e = jy8Var2;
            jy8Var2.setAllCaps(false);
            jy8Var2.setMinWidth(L);
            jy8Var2.setMinimumWidth(L);
            jy8Var2.setTextSize(1, 14.0f);
            int i2 = brb.Ii;
            asb.X(jy8Var2, i2, null);
            jy8Var2.setText(nd6.M0(2131744480, null));
            hg0 H0 = brb.H0(hm.L(3.0f), brb.w0(null, i2, false));
            wrb g = asb.g(i2, 25);
            jy8Var2.setBackground(H0);
            asb.j(jy8Var2, H0, null, g, null);
            jy8Var2.setTypeface(hm.o());
            w5f.a(jy8Var2, 8.0f, 0.0f, 8.0f, 0.0f);
            jy8Var2.setOutlineProvider(null);
            addView(jy8Var2, dve.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            k1 k1Var = new k1(this, (byte) 11);
            jy8Var.setOnClickListener(k1Var);
            jy8Var2.setOnClickListener(k1Var);
            c(false);
        } else {
            this.f = null;
            this.e = null;
        }
        TextView textView = new TextView(context);
        this.b = textView;
        asb.X(textView, brb.G6, null);
        um8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(dve.y());
        addView(textView, dve.i(-2.0f, -2.0f, 8388611, 71.0f, 10.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        asb.X(textView2, brb.z6, null);
        um8.w(textView2, 1, 13.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setGravity(dve.y());
        addView(textView2, dve.i(-2.0f, -2.0f, 8388611, 71.0f, 35.0f, 21.0f, 0.0f));
        df0 df0Var = new df0(context);
        this.d = df0Var;
        df0Var.setAspectFit(true);
        df0Var.setLayerNum(1);
        addView(df0Var, dve.i(48.0f, 48.0f, 8388659, 12.0f, 8.0f, 0.0f, 0.0f));
    }

    public final void a(boolean z, boolean z2, boolean z3) {
        dt dtVar;
        int i;
        if (this.a && this.x != z) {
            this.x = z;
            c(z2);
            if (z3 && (dtVar = this.w) != null) {
                o oVar = (o) dtVar;
                ht htVar = ((gt) oVar.b).d;
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) oVar.c;
                zj6 zj6Var = htVar.a;
                int i2 = 1;
                if (z) {
                    a(false, false, false);
                    if (zj6Var.h(stickerSetCovered.set.id) < 0) {
                        jy8 jy8Var = this.f;
                        if (jy8Var != null) {
                            jy8Var.a(true, true);
                        }
                        zj6Var.k(stickerSetCovered.set.id, stickerSetCovered);
                    } else {
                        return;
                    }
                }
                i = ((e) htVar).currentAccount;
                iu6 d0 = iu6.d0(i);
                Activity parentActivity = htVar.getParentActivity();
                if (z) {
                    i2 = 2;
                }
                d0.i2(parentActivity, stickerSetCovered, i2, htVar, false, false);
            }
        }
    }

    public final void b(TLRPC.StickerSetCovered stickerSetCovered, boolean z) {
        TLRPC.Document document;
        ep5 k;
        this.h = z;
        this.s = stickerSetCovered;
        setWillNotDraw(!z);
        this.b.setText(this.s.set.title);
        TLRPC.StickerSet stickerSet = stickerSetCovered.set;
        boolean z2 = stickerSet.emojis;
        int i = stickerSet.count;
        TextView textView = this.c;
        if (z2) {
            textView.setText(nd6.G(i, "EmojiCount", new Object[0]));
        } else {
            textView.setText(nd6.G(i, "Stickers", new Object[0]));
        }
        if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
            ArrayList<TLRPC.Document> arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
            if (arrayList == null) {
                return;
            }
            long j = stickerSetCovered.set.thumb_document_id;
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    document = arrayList.get(i2);
                    if (document != null && document.id == j) {
                        break;
                    }
                    i2++;
                } else {
                    document = null;
                    break;
                }
            }
            if (document == null && !arrayList.isEmpty()) {
                document = arrayList.get(0);
            }
        } else {
            document = stickerSetCovered.cover;
            if (document == null) {
                if (!stickerSetCovered.covers.isEmpty()) {
                    document = stickerSetCovered.covers.get(0);
                } else {
                    document = null;
                }
            }
        }
        df0 df0Var = this.d;
        if (document != null) {
            TLObject w = ad4.w(stickerSetCovered.set.thumbs, 90, false, null, false);
            if (w == null) {
                w = document;
            }
            gjb d = sq3.d(stickerSetCovered.set.thumbs, brb.a7, 1.0f, false);
            boolean z3 = w instanceof TLRPC.Document;
            if (z3) {
                k = ep5.c(ad4.w(document.thumbs, 90, false, null, false), document);
            } else {
                k = ep5.k((TLRPC.PhotoSize) w, document, stickerSetCovered.set.thumb_version);
            }
            if (z3 && (s67.K2(document, true) || s67.M4(document))) {
                if (d != null) {
                    df0Var.q(ep5.b(document), "50_50", d, stickerSetCovered);
                    return;
                } else {
                    df0Var.j(ep5.b(document), "50_50", k, null, 0, stickerSetCovered);
                    return;
                }
            } else if (k != null && k.p == 1) {
                df0Var.o(k, "50_50", "tgs", d, stickerSetCovered);
                return;
            } else {
                df0Var.o(k, "50_50", "webp", d, stickerSetCovered);
                return;
            }
        }
        df0Var.o(null, null, "webp", null, stickerSetCovered);
    }

    public final void c(boolean z) {
        int i;
        jy8 jy8Var;
        if (this.a) {
            AnimatorSet animatorSet = this.r;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            boolean z2 = this.x;
            float f = 0.0f;
            float f2 = 1.0f;
            if (!z2) {
                f2 = 0.0f;
                f = 1.0f;
            }
            int i2 = 4;
            jy8 jy8Var2 = this.f;
            jy8 jy8Var3 = this.e;
            if (z) {
                if (z2) {
                    jy8Var = jy8Var3;
                } else {
                    jy8Var = jy8Var2;
                }
                this.n = jy8Var;
                jy8Var2.setVisibility(0);
                jy8Var3.setVisibility(0);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.r = animatorSet2;
                animatorSet2.setDuration(250L);
                AnimatorSet animatorSet3 = this.r;
                Property property = View.ALPHA;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(jy8Var3, property, f2);
                Property property2 = View.SCALE_X;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(jy8Var3, property2, f2);
                float[] fArr = {f2};
                Property property3 = View.SCALE_Y;
                animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(jy8Var3, property3, fArr), ObjectAnimator.ofFloat(jy8Var2, property, f), ObjectAnimator.ofFloat(jy8Var2, property2, f), ObjectAnimator.ofFloat(jy8Var2, property3, f));
                this.r.addListener(new h0(this, (byte) 12));
                this.r.setInterpolator(new OvershootInterpolator(1.02f));
                this.r.start();
                return;
            }
            if (z2) {
                i = 0;
            } else {
                i = 4;
            }
            jy8Var3.setVisibility(i);
            jy8Var3.setAlpha(f2);
            jy8Var3.setScaleX(f2);
            jy8Var3.setScaleY(f2);
            if (!this.x) {
                i2 = 0;
            }
            jy8Var2.setVisibility(i2);
            jy8Var2.setAlpha(f);
            jy8Var2.setScaleX(f);
            jy8Var2.setScaleY(f);
        }
    }

    public TLRPC.StickerSetCovered getStickersSet() {
        return this.s;
    }

    @Override
    public final boolean isChecked() {
        return this.x;
    }

    @Override
    public final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        if (this.a && view == this.b) {
            i2 += Math.max(this.f.getMeasuredWidth(), this.e.getMeasuredWidth());
        }
        super.measureChildWithMargins(view, i, i2, i3, i4);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.h) {
            canvas.drawLine(0.0f, getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, brb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(64.0f) + (this.h ? 1 : 0), 1073741824));
    }

    @Override
    public void setChecked(boolean z) {
        a(z, true, true);
    }

    public void setOnCheckedChangeListener(dt dtVar) {
        this.w = dtVar;
    }

    @Override
    public final void toggle() {
        if (this.a) {
            setChecked(!this.x);
        }
    }
}
