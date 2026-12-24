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
public final class dt extends FrameLayout implements Checkable {
    public final boolean a;
    public final TextView b;
    public final TextView c;
    public final mf0 d;
    public final w69 e;
    public final w69 f;
    public boolean h;
    public Button n;
    public AnimatorSet r;
    public TLRPC.StickerSetCovered s;
    public ct w;
    public boolean x;

    public dt(Context context, boolean z) {
        super(context);
        this.a = z;
        if (z) {
            w69 w69Var = new w69(context);
            this.f = w69Var;
            this.n = w69Var;
            w69Var.setText(wi6.M0(2131754479, null));
            r1c.X(w69Var, p0c.Bi, null);
            w69Var.setProgressColor(p0c.v0(null, p0c.wi, false));
            int i = p0c.xi;
            int v0 = p0c.v0(null, i, false);
            p0c.v0(null, p0c.zi, false);
            w69Var.setBackground(g0c.e(v0, 14.0f));
            Drawable background = w69Var.getBackground();
            n1c M = r1c.M(i);
            w69Var.setBackground(background);
            r1c.j(w69Var, background, M, null, null);
            addView(w69Var, n6f.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            int M2 = bm.M(60.0f);
            w69 w69Var2 = new w69(context);
            this.e = w69Var2;
            w69Var2.setAllCaps(false);
            w69Var2.setMinWidth(M2);
            w69Var2.setMinimumWidth(M2);
            w69Var2.setTextSize(1, 14.0f);
            int i2 = p0c.Ai;
            r1c.X(w69Var2, i2, null);
            w69Var2.setText(wi6.M0(2131744336, null));
            tx9 H0 = p0c.H0(bm.M(3.0f), p0c.v0(null, i2, false));
            n1c g = r1c.g(i2, 25);
            w69Var2.setBackground(H0);
            r1c.j(w69Var2, H0, null, g, null);
            w69Var2.setTypeface(bm.o());
            fhf.a(w69Var2, 8.0f, 0.0f, 8.0f, 0.0f);
            w69Var2.setOutlineProvider(null);
            addView(w69Var2, n6f.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            k1 k1Var = new k1(this, (byte) 11);
            w69Var.setOnClickListener(k1Var);
            w69Var2.setOnClickListener(k1Var);
            c(false);
        } else {
            this.f = null;
            this.e = null;
        }
        TextView textView = new TextView(context);
        this.b = textView;
        r1c.X(textView, p0c.A6, null);
        vu8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(n6f.y());
        addView(textView, n6f.i(-2.0f, -2.0f, 8388611, 71.0f, 10.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        r1c.X(textView2, p0c.t6, null);
        vu8.x(textView2, 1, 13.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setGravity(n6f.y());
        addView(textView2, n6f.i(-2.0f, -2.0f, 8388611, 71.0f, 35.0f, 21.0f, 0.0f));
        mf0 mf0Var = new mf0(context);
        this.d = mf0Var;
        mf0Var.setAspectFit(true);
        mf0Var.setLayerNum(1);
        addView(mf0Var, n6f.i(48.0f, 48.0f, 8388659, 12.0f, 8.0f, 0.0f, 0.0f));
    }

    public final void a(boolean z, boolean z2, boolean z3) {
        ct ctVar;
        int i;
        if (this.a && this.x != z) {
            this.x = z;
            c(z2);
            if (z3 && (ctVar = this.w) != null) {
                o oVar = (o) ctVar;
                gt gtVar = ((ft) oVar.b).d;
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) oVar.c;
                kp6 kp6Var = gtVar.a;
                int i2 = 1;
                if (z) {
                    a(false, false, false);
                    if (kp6Var.h(stickerSetCovered.set.id) < 0) {
                        w69 w69Var = this.f;
                        if (w69Var != null) {
                            w69Var.a(true, true);
                        }
                        kp6Var.k(stickerSetCovered.set.id, stickerSetCovered);
                    } else {
                        return;
                    }
                }
                i = ((e) gtVar).currentAccount;
                uz6 e0 = uz6.e0(i);
                Activity parentActivity = gtVar.getParentActivity();
                if (z) {
                    i2 = 2;
                }
                e0.j2(parentActivity, stickerSetCovered, i2, gtVar, false, false);
            }
        }
    }

    public final void b(TLRPC.StickerSetCovered stickerSetCovered, boolean z) {
        TLRPC.Document document;
        gu5 k;
        this.h = z;
        this.s = stickerSetCovered;
        setWillNotDraw(!z);
        this.b.setText(this.s.set.title);
        TLRPC.StickerSet stickerSet = stickerSetCovered.set;
        boolean z2 = stickerSet.emojis;
        int i = stickerSet.count;
        TextView textView = this.c;
        if (z2) {
            textView.setText(wi6.G(i, "EmojiCount", new Object[0]));
        } else {
            textView.setText(wi6.G(i, "Stickers", new Object[0]));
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
        mf0 mf0Var = this.d;
        if (document != null) {
            TLObject y = uf4.y(stickerSetCovered.set.thumbs, 90, false, null, false);
            if (y == null) {
                y = document;
            }
            tsb d = os3.d(stickerSetCovered.set.thumbs, p0c.U6, 1.0f, false);
            boolean z3 = y instanceof TLRPC.Document;
            if (z3) {
                k = gu5.c(uf4.y(document.thumbs, 90, false, null, false), document);
            } else {
                k = gu5.k((TLRPC.PhotoSize) y, document, stickerSetCovered.set.thumb_version);
            }
            if (z3 && (fc7.Q2(document, true) || fc7.X4(document))) {
                if (d != null) {
                    mf0Var.q(gu5.b(document), "50_50", d, stickerSetCovered);
                    return;
                } else {
                    mf0Var.j(gu5.b(document), "50_50", k, null, 0, stickerSetCovered);
                    return;
                }
            } else if (k != null && k.p == 1) {
                mf0Var.o(k, "50_50", "tgs", d, stickerSetCovered);
                return;
            } else {
                mf0Var.o(k, "50_50", "webp", d, stickerSetCovered);
                return;
            }
        }
        mf0Var.o(null, null, "webp", null, stickerSetCovered);
    }

    public final void c(boolean z) {
        int i;
        w69 w69Var;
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
            w69 w69Var2 = this.f;
            w69 w69Var3 = this.e;
            if (z) {
                if (z2) {
                    w69Var = w69Var3;
                } else {
                    w69Var = w69Var2;
                }
                this.n = w69Var;
                w69Var2.setVisibility(0);
                w69Var3.setVisibility(0);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.r = animatorSet2;
                animatorSet2.setDuration(250L);
                AnimatorSet animatorSet3 = this.r;
                Property property = View.ALPHA;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(w69Var3, property, f2);
                Property property2 = View.SCALE_X;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(w69Var3, property2, f2);
                float[] fArr = {f2};
                Property property3 = View.SCALE_Y;
                animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(w69Var3, property3, fArr), ObjectAnimator.ofFloat(w69Var2, property, f), ObjectAnimator.ofFloat(w69Var2, property2, f), ObjectAnimator.ofFloat(w69Var2, property3, f));
                this.r.addListener(new h0(this, (byte) 10));
                this.r.setInterpolator(new OvershootInterpolator(1.02f));
                this.r.start();
                return;
            }
            if (z2) {
                i = 0;
            } else {
                i = 4;
            }
            w69Var3.setVisibility(i);
            w69Var3.setAlpha(f2);
            w69Var3.setScaleX(f2);
            w69Var3.setScaleY(f2);
            if (!this.x) {
                i2 = 0;
            }
            w69Var2.setVisibility(i2);
            w69Var2.setAlpha(f);
            w69Var2.setScaleX(f);
            w69Var2.setScaleY(f);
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
            canvas.drawLine(0.0f, getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, p0c.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(64.0f) + (this.h ? 1 : 0), 1073741824));
    }

    @Override
    public void setChecked(boolean z) {
        a(z, true, true);
    }

    public void setOnCheckedChangeListener(ct ctVar) {
        this.w = ctVar;
    }

    @Override
    public final void toggle() {
        if (this.a) {
            setChecked(!this.x);
        }
    }
}
