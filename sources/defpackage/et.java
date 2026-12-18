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
    public final xf0 d;
    public final ub9 e;
    public final ub9 f;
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
            ub9 ub9Var = new ub9(context);
            this.f = ub9Var;
            this.n = ub9Var;
            ub9Var.setText(on6.M0(2131754479, null));
            m7c.X(ub9Var, j6c.Bi, null);
            ub9Var.setProgressColor(j6c.v0(null, j6c.wi, false));
            int i = j6c.xi;
            int v0 = j6c.v0(null, i, false);
            j6c.v0(null, j6c.zi, false);
            ub9Var.setBackground(b6c.e(v0, 14.0f));
            Drawable background = ub9Var.getBackground();
            i7c M = m7c.M(i);
            ub9Var.setBackground(background);
            m7c.j(ub9Var, background, M, null, null);
            addView(ub9Var, zdf.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            int M2 = cm.M(60.0f);
            ub9 ub9Var2 = new ub9(context);
            this.e = ub9Var2;
            ub9Var2.setAllCaps(false);
            ub9Var2.setMinWidth(M2);
            ub9Var2.setMinimumWidth(M2);
            ub9Var2.setTextSize(1, 14.0f);
            int i2 = j6c.Ai;
            m7c.X(ub9Var2, i2, null);
            ub9Var2.setText(on6.M0(2131744379, null));
            w2a G0 = j6c.G0(cm.M(3.0f), j6c.v0(null, i2, false));
            i7c g = m7c.g(i2, 25);
            ub9Var2.setBackground(G0);
            m7c.j(ub9Var2, G0, null, g, null);
            ub9Var2.setTypeface(cm.o());
            wof.a(ub9Var2, 8.0f, 0.0f, 8.0f, 0.0f);
            ub9Var2.setOutlineProvider(null);
            addView(ub9Var2, zdf.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            j1 j1Var = new j1(this, (byte) 11);
            ub9Var.setOnClickListener(j1Var);
            ub9Var2.setOnClickListener(j1Var);
            c(false);
        } else {
            this.f = null;
            this.e = null;
        }
        TextView textView = new TextView(context);
        this.b = textView;
        m7c.X(textView, j6c.A6, null);
        wz8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(zdf.y());
        addView(textView, zdf.i(-2.0f, -2.0f, 8388611, 71.0f, 10.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        m7c.X(textView2, j6c.t6, null);
        wz8.x(textView2, 1, 13.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setGravity(zdf.y());
        addView(textView2, zdf.i(-2.0f, -2.0f, 8388611, 71.0f, 35.0f, 21.0f, 0.0f));
        xf0 xf0Var = new xf0(context);
        this.d = xf0Var;
        xf0Var.setAspectFit(true);
        xf0Var.setLayerNum(1);
        addView(xf0Var, zdf.i(48.0f, 48.0f, 8388659, 12.0f, 8.0f, 0.0f, 0.0f));
    }

    public final void a(boolean z, boolean z2, boolean z3) {
        dt dtVar;
        int i;
        if (this.a && this.x != z) {
            this.x = z;
            c(z2);
            if (z3 && (dtVar = this.w) != null) {
                n nVar = (n) dtVar;
                ht htVar = ((gt) nVar.b).d;
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) nVar.c;
                cu6 cu6Var = htVar.a;
                int i2 = 1;
                if (z) {
                    a(false, false, false);
                    if (cu6Var.h(stickerSetCovered.set.id) < 0) {
                        ub9 ub9Var = this.f;
                        if (ub9Var != null) {
                            ub9Var.a(true, true);
                        }
                        cu6Var.k(stickerSetCovered.set.id, stickerSetCovered);
                    } else {
                        return;
                    }
                }
                i = ((e) htVar).currentAccount;
                l47 d0 = l47.d0(i);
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
        qy5 k;
        this.h = z;
        this.s = stickerSetCovered;
        setWillNotDraw(!z);
        this.b.setText(this.s.set.title);
        TLRPC.StickerSet stickerSet = stickerSetCovered.set;
        boolean z2 = stickerSet.emojis;
        int i = stickerSet.count;
        TextView textView = this.c;
        if (z2) {
            textView.setText(on6.G(i, "EmojiCount", new Object[0]));
        } else {
            textView.setText(on6.G(i, "Stickers", new Object[0]));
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
        xf0 xf0Var = this.d;
        if (document != null) {
            TLObject x = kj4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
            if (x == null) {
                x = document;
            }
            oyb d = av3.d(stickerSetCovered.set.thumbs, j6c.U6, 1.0f, false);
            boolean z3 = x instanceof TLRPC.Document;
            if (z3) {
                k = qy5.c(kj4.x(document.thumbs, 90, false, null, false), document);
            } else {
                k = qy5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
            }
            if (z3 && (ug7.P2(document, true) || ug7.S4(document))) {
                if (d != null) {
                    xf0Var.q(qy5.b(document), "50_50", d, stickerSetCovered);
                    return;
                } else {
                    xf0Var.j(qy5.b(document), "50_50", k, null, 0, stickerSetCovered);
                    return;
                }
            } else if (k != null && k.p == 1) {
                xf0Var.o(k, "50_50", "tgs", d, stickerSetCovered);
                return;
            } else {
                xf0Var.o(k, "50_50", "webp", d, stickerSetCovered);
                return;
            }
        }
        xf0Var.o(null, null, "webp", null, stickerSetCovered);
    }

    public final void c(boolean z) {
        int i;
        ub9 ub9Var;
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
            ub9 ub9Var2 = this.f;
            ub9 ub9Var3 = this.e;
            if (z) {
                if (z2) {
                    ub9Var = ub9Var3;
                } else {
                    ub9Var = ub9Var2;
                }
                this.n = ub9Var;
                ub9Var2.setVisibility(0);
                ub9Var3.setVisibility(0);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.r = animatorSet2;
                animatorSet2.setDuration(250L);
                AnimatorSet animatorSet3 = this.r;
                Property property = View.ALPHA;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ub9Var3, property, f2);
                Property property2 = View.SCALE_X;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ub9Var3, property2, f2);
                float[] fArr = {f2};
                Property property3 = View.SCALE_Y;
                animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(ub9Var3, property3, fArr), ObjectAnimator.ofFloat(ub9Var2, property, f), ObjectAnimator.ofFloat(ub9Var2, property2, f), ObjectAnimator.ofFloat(ub9Var2, property3, f));
                this.r.addListener(new g0(this, (byte) 10));
                this.r.setInterpolator(new OvershootInterpolator(1.02f));
                this.r.start();
                return;
            }
            if (z2) {
                i = 0;
            } else {
                i = 4;
            }
            ub9Var3.setVisibility(i);
            ub9Var3.setAlpha(f2);
            ub9Var3.setScaleX(f2);
            ub9Var3.setScaleY(f2);
            if (!this.x) {
                i2 = 0;
            }
            ub9Var2.setVisibility(i2);
            ub9Var2.setAlpha(f);
            ub9Var2.setScaleX(f);
            ub9Var2.setScaleY(f);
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
            canvas.drawLine(0.0f, getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, j6c.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(64.0f) + (this.h ? 1 : 0), 1073741824));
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
