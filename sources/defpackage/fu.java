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
public final class fu extends FrameLayout implements Checkable {
    public final boolean a;
    public final TextView b;
    public final TextView c;
    public final yg0 d;
    public final mc9 e;
    public final mc9 f;
    public boolean h;
    public Button n;
    public AnimatorSet r;
    public TLRPC.StickerSetCovered s;
    public eu w;
    public boolean x;

    public fu(Context context, boolean z) {
        super(context);
        this.a = z;
        if (z) {
            mc9 mc9Var = new mc9(context);
            this.f = mc9Var;
            this.n = mc9Var;
            mc9Var.setText(uo6.M0(2131754479, null));
            f8c.X(mc9Var, d7c.Bi, null);
            mc9Var.setProgressColor(d7c.v0(null, d7c.wi, false));
            int i = d7c.xi;
            int v0 = d7c.v0(null, i, false);
            d7c.v0(null, d7c.zi, false);
            mc9Var.setBackground(v6c.e(v0, 14.0f));
            Drawable background = mc9Var.getBackground();
            b8c M = f8c.M(i);
            mc9Var.setBackground(background);
            f8c.j(mc9Var, background, M, null, null);
            addView(mc9Var, eff.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            int M2 = cn.M(60.0f);
            mc9 mc9Var2 = new mc9(context);
            this.e = mc9Var2;
            mc9Var2.setAllCaps(false);
            mc9Var2.setMinWidth(M2);
            mc9Var2.setMinimumWidth(M2);
            mc9Var2.setTextSize(1, 14.0f);
            int i2 = d7c.Ai;
            f8c.X(mc9Var2, i2, null);
            mc9Var2.setText(uo6.M0(2131744308, null));
            k3a H0 = d7c.H0(cn.M(3.0f), d7c.v0(null, i2, false));
            b8c g = f8c.g(i2, 25);
            mc9Var2.setBackground(H0);
            f8c.j(mc9Var2, H0, null, g, null);
            mc9Var2.setTypeface(cn.o());
            cqf.a(mc9Var2, 8.0f, 0.0f, 8.0f, 0.0f);
            mc9Var2.setOutlineProvider(null);
            addView(mc9Var2, eff.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            j1 j1Var = new j1(this, (byte) 12);
            mc9Var.setOnClickListener(j1Var);
            mc9Var2.setOnClickListener(j1Var);
            c(false);
        } else {
            this.f = null;
            this.e = null;
        }
        TextView textView = new TextView(context);
        this.b = textView;
        f8c.X(textView, d7c.A6, null);
        k09.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(eff.y());
        addView(textView, eff.i(-2.0f, -2.0f, 8388611, 71.0f, 10.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        f8c.X(textView2, d7c.t6, null);
        k09.x(textView2, 1, 13.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setGravity(eff.y());
        addView(textView2, eff.i(-2.0f, -2.0f, 8388611, 71.0f, 35.0f, 21.0f, 0.0f));
        yg0 yg0Var = new yg0(context);
        this.d = yg0Var;
        yg0Var.setAspectFit(true);
        yg0Var.setLayerNum(1);
        addView(yg0Var, eff.i(48.0f, 48.0f, 8388659, 12.0f, 8.0f, 0.0f, 0.0f));
    }

    public final void a(boolean z, boolean z2, boolean z3) {
        eu euVar;
        int i;
        if (this.a && this.x != z) {
            this.x = z;
            c(z2);
            if (z3 && (euVar = this.w) != null) {
                n nVar = (n) euVar;
                iu iuVar = ((hu) nVar.b).d;
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) nVar.c;
                jv6 jv6Var = iuVar.a;
                int i2 = 1;
                if (z) {
                    a(false, false, false);
                    if (jv6Var.h(stickerSetCovered.set.id) < 0) {
                        mc9 mc9Var = this.f;
                        if (mc9Var != null) {
                            mc9Var.a(true, true);
                        }
                        jv6Var.k(stickerSetCovered.set.id, stickerSetCovered);
                    } else {
                        return;
                    }
                }
                i = ((e) iuVar).currentAccount;
                i57 e0 = i57.e0(i);
                Activity parentActivity = iuVar.getParentActivity();
                if (z) {
                    i2 = 2;
                }
                e0.j2(parentActivity, stickerSetCovered, i2, iuVar, false, false);
            }
        }
    }

    public final void b(TLRPC.StickerSetCovered stickerSetCovered, boolean z) {
        TLRPC.Document document;
        tz5 k;
        this.h = z;
        this.s = stickerSetCovered;
        setWillNotDraw(!z);
        this.b.setText(this.s.set.title);
        TLRPC.StickerSet stickerSet = stickerSetCovered.set;
        boolean z2 = stickerSet.emojis;
        int i = stickerSet.count;
        TextView textView = this.c;
        if (z2) {
            textView.setText(uo6.G(i, "EmojiCount", new Object[0]));
        } else {
            textView.setText(uo6.G(i, "Stickers", new Object[0]));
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
        yg0 yg0Var = this.d;
        if (document != null) {
            TLObject y = mk4.y(stickerSetCovered.set.thumbs, 90, false, null, false);
            if (y == null) {
                y = document;
            }
            jzb d = fw3.d(stickerSetCovered.set.thumbs, d7c.U6, 1.0f, false);
            boolean z3 = y instanceof TLRPC.Document;
            if (z3) {
                k = tz5.c(mk4.y(document.thumbs, 90, false, null, false), document);
            } else {
                k = tz5.k((TLRPC.PhotoSize) y, document, stickerSetCovered.set.thumb_version);
            }
            if (z3 && (qh7.U2(document, true) || qh7.Z4(document))) {
                if (d != null) {
                    yg0Var.q(tz5.b(document), "50_50", d, stickerSetCovered);
                    return;
                } else {
                    yg0Var.j(tz5.b(document), "50_50", k, null, 0, stickerSetCovered);
                    return;
                }
            } else if (k != null && k.p == 1) {
                yg0Var.o(k, "50_50", "tgs", d, stickerSetCovered);
                return;
            } else {
                yg0Var.o(k, "50_50", "webp", d, stickerSetCovered);
                return;
            }
        }
        yg0Var.o(null, null, "webp", null, stickerSetCovered);
    }

    public final void c(boolean z) {
        int i;
        mc9 mc9Var;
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
            mc9 mc9Var2 = this.f;
            mc9 mc9Var3 = this.e;
            if (z) {
                if (z2) {
                    mc9Var = mc9Var3;
                } else {
                    mc9Var = mc9Var2;
                }
                this.n = mc9Var;
                mc9Var2.setVisibility(0);
                mc9Var3.setVisibility(0);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.r = animatorSet2;
                animatorSet2.setDuration(250L);
                AnimatorSet animatorSet3 = this.r;
                Property property = View.ALPHA;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(mc9Var3, property, f2);
                Property property2 = View.SCALE_X;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(mc9Var3, property2, f2);
                float[] fArr = {f2};
                Property property3 = View.SCALE_Y;
                animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(mc9Var3, property3, fArr), ObjectAnimator.ofFloat(mc9Var2, property, f), ObjectAnimator.ofFloat(mc9Var2, property2, f), ObjectAnimator.ofFloat(mc9Var2, property3, f));
                this.r.addListener(new g0(this, (byte) 12));
                this.r.setInterpolator(new OvershootInterpolator(1.02f));
                this.r.start();
                return;
            }
            if (z2) {
                i = 0;
            } else {
                i = 4;
            }
            mc9Var3.setVisibility(i);
            mc9Var3.setAlpha(f2);
            mc9Var3.setScaleX(f2);
            mc9Var3.setScaleY(f2);
            if (!this.x) {
                i2 = 0;
            }
            mc9Var2.setVisibility(i2);
            mc9Var2.setAlpha(f);
            mc9Var2.setScaleX(f);
            mc9Var2.setScaleY(f);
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
            canvas.drawLine(0.0f, getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, d7c.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(64.0f) + (this.h ? 1 : 0), 1073741824));
    }

    @Override
    public void setChecked(boolean z) {
        a(z, true, true);
    }

    public void setOnCheckedChangeListener(eu euVar) {
        this.w = euVar;
    }

    @Override
    public final void toggle() {
        if (this.a) {
            setChecked(!this.x);
        }
    }
}
