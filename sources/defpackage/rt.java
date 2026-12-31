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
public final class rt extends FrameLayout implements Checkable {
    public final boolean a;
    public final TextView b;
    public final TextView c;
    public final wf0 d;
    public final w09 e;
    public final w09 f;
    public boolean h;
    public Button n;
    public AnimatorSet r;
    public szc s;
    public qt w;
    public boolean x;

    public rt(Context context, boolean z) {
        super(context);
        this.a = z;
        if (z) {
            w09 w09Var = new w09(context);
            this.f = w09Var;
            this.n = w09Var;
            w09Var.setText(rf6.M0(2131754479, null));
            bwe.X(w09Var, ave.Bi, null);
            w09Var.setProgressColor(ave.v0(null, ave.wi, false));
            int i = ave.xi;
            int v0 = ave.v0(null, i, false);
            ave.v0(null, ave.zi, false);
            w09Var.setBackground(sue.e(v0, 14.0f));
            Drawable background = w09Var.getBackground();
            xve M = bwe.M(i);
            w09Var.setBackground(background);
            bwe.j(w09Var, background, M, null, null);
            addView(w09Var, g2i.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            int M2 = pm.M(60.0f);
            w09 w09Var2 = new w09(context);
            this.e = w09Var2;
            w09Var2.setAllCaps(false);
            w09Var2.setMinWidth(M2);
            w09Var2.setMinimumWidth(M2);
            w09Var2.setTextSize(1, 14.0f);
            int i2 = ave.Ai;
            bwe.X(w09Var2, i2, null);
            w09Var2.setText(rf6.M0(2131744273, null));
            rq9 H0 = ave.H0(pm.M(3.0f), ave.v0(null, i2, false));
            xve g = bwe.g(i2, 25);
            w09Var2.setBackground(H0);
            bwe.j(w09Var2, H0, null, g, null);
            w09Var2.setTypeface(pm.o());
            mei.a(w09Var2, 8.0f, 0.0f, 8.0f, 0.0f);
            w09Var2.setOutlineProvider(null);
            addView(w09Var2, g2i.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            j1 j1Var = new j1(this, (byte) 12);
            w09Var.setOnClickListener(j1Var);
            w09Var2.setOnClickListener(j1Var);
            c(false);
        } else {
            this.f = null;
            this.e = null;
        }
        TextView textView = new TextView(context);
        this.b = textView;
        bwe.X(textView, ave.A6, null);
        qp8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(g2i.y());
        addView(textView, g2i.i(-2.0f, -2.0f, 8388611, 71.0f, 10.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        bwe.X(textView2, ave.t6, null);
        qp8.x(textView2, 1, 13.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setGravity(g2i.y());
        addView(textView2, g2i.i(-2.0f, -2.0f, 8388611, 71.0f, 35.0f, 21.0f, 0.0f));
        wf0 wf0Var = new wf0(context);
        this.d = wf0Var;
        wf0Var.setAspectFit(true);
        wf0Var.setLayerNum(1);
        addView(wf0Var, g2i.i(48.0f, 48.0f, 8388659, 12.0f, 8.0f, 0.0f, 0.0f));
    }

    public final void a(boolean z, boolean z2, boolean z3) {
        qt qtVar;
        int i;
        if (this.a && this.x != z) {
            this.x = z;
            c(z2);
            if (z3 && (qtVar = this.w) != null) {
                n nVar = (n) qtVar;
                tt ttVar = (tt) ((st) nVar.b).e;
                szc szcVar = (szc) nVar.c;
                bm6 bm6Var = ttVar.a;
                int i2 = 1;
                if (z) {
                    a(false, false, false);
                    if (bm6Var.h(szcVar.set.id) < 0) {
                        w09 w09Var = this.f;
                        if (w09Var != null) {
                            w09Var.a(true, true);
                        }
                        bm6Var.k(szcVar.set.id, szcVar);
                    } else {
                        return;
                    }
                }
                i = ((e) ttVar).currentAccount;
                cw6 e0 = cw6.e0(i);
                Activity parentActivity = ttVar.getParentActivity();
                if (z) {
                    i2 = 2;
                }
                e0.j2(parentActivity, szcVar, i2, ttVar, false, false);
            }
        }
    }

    public final void b(szc szcVar, boolean z) {
        TLRPC.Document document;
        tq5 k;
        this.h = z;
        this.s = szcVar;
        setWillNotDraw(!z);
        this.b.setText(this.s.set.title);
        rzc rzcVar = szcVar.set;
        boolean z2 = rzcVar.emojis;
        int i = rzcVar.count;
        TextView textView = this.c;
        if (z2) {
            textView.setText(rf6.G(i, "EmojiCount", new Object[0]));
        } else {
            textView.setText(rf6.G(i, "Stickers", new Object[0]));
        }
        if (szcVar instanceof uzc) {
            ArrayList<TLRPC.Document> arrayList = ((uzc) szcVar).documents;
            if (arrayList == null) {
                return;
            }
            long j = szcVar.set.thumb_document_id;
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
            document = szcVar.cover;
            if (document == null) {
                if (!szcVar.covers.isEmpty()) {
                    document = szcVar.covers.get(0);
                } else {
                    document = null;
                }
            }
        }
        wf0 wf0Var = this.d;
        if (document != null) {
            TLObject y = le4.y(szcVar.set.thumbs, 90, false, null, false);
            if (y == null) {
                y = document;
            }
            ijb d = lr3.d(szcVar.set.thumbs, ave.U6, 1.0f, false);
            boolean z3 = y instanceof TLRPC.Document;
            if (z3) {
                k = tq5.d(le4.y(document.thumbs, 90, false, null, false), document);
            } else {
                k = tq5.k((TLRPC.PhotoSize) y, document, szcVar.set.thumb_version);
            }
            if (z3 && (z77.W2(document, true) || z77.b5(document))) {
                if (d != null) {
                    wf0Var.q(tq5.c(document), "50_50", d, szcVar);
                    return;
                } else {
                    wf0Var.j(tq5.c(document), "50_50", k, null, 0, szcVar);
                    return;
                }
            } else if (k != null && k.p == 1) {
                wf0Var.o(k, "50_50", "tgs", d, szcVar);
                return;
            } else {
                wf0Var.o(k, "50_50", "webp", d, szcVar);
                return;
            }
        }
        wf0Var.o(null, null, "webp", null, szcVar);
    }

    public final void c(boolean z) {
        int i;
        w09 w09Var;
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
            w09 w09Var2 = this.f;
            w09 w09Var3 = this.e;
            if (z) {
                if (z2) {
                    w09Var = w09Var3;
                } else {
                    w09Var = w09Var2;
                }
                this.n = w09Var;
                w09Var2.setVisibility(0);
                w09Var3.setVisibility(0);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.r = animatorSet2;
                animatorSet2.setDuration(250L);
                AnimatorSet animatorSet3 = this.r;
                Property property = View.ALPHA;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(w09Var3, property, f2);
                Property property2 = View.SCALE_X;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(w09Var3, property2, f2);
                float[] fArr = {f2};
                Property property3 = View.SCALE_Y;
                animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(w09Var3, property3, fArr), ObjectAnimator.ofFloat(w09Var2, property, f), ObjectAnimator.ofFloat(w09Var2, property2, f), ObjectAnimator.ofFloat(w09Var2, property3, f));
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
            w09Var3.setVisibility(i);
            w09Var3.setAlpha(f2);
            w09Var3.setScaleX(f2);
            w09Var3.setScaleY(f2);
            if (!this.x) {
                i2 = 0;
            }
            w09Var2.setVisibility(i2);
            w09Var2.setAlpha(f);
            w09Var2.setScaleX(f);
            w09Var2.setScaleY(f);
        }
    }

    public szc getStickersSet() {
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
            canvas.drawLine(0.0f, getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, ave.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(64.0f) + (this.h ? 1 : 0), 1073741824));
    }

    @Override
    public void setChecked(boolean z) {
        a(z, true, true);
    }

    public void setOnCheckedChangeListener(qt qtVar) {
        this.w = qtVar;
    }

    @Override
    public final void toggle() {
        if (this.a) {
            setChecked(!this.x);
        }
    }
}
