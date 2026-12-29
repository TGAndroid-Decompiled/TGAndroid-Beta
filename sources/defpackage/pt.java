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
public final class pt extends FrameLayout implements Checkable {
    public final boolean a;
    public final TextView b;
    public final TextView c;
    public final cg0 d;
    public final d69 e;
    public final d69 f;
    public boolean h;
    public Button n;
    public AnimatorSet r;
    public juc s;
    public ot w;
    public boolean x;

    public pt(Context context, boolean z) {
        super(context);
        this.a = z;
        if (z) {
            d69 d69Var = new d69(context);
            this.f = d69Var;
            this.n = d69Var;
            d69Var.setText(fj6.M0(2131754479, null));
            ane.X(d69Var, yle.Bi, null);
            d69Var.setProgressColor(yle.v0(null, yle.wi, false));
            int i = yle.xi;
            int v0 = yle.v0(null, i, false);
            yle.v0(null, yle.zi, false);
            d69Var.setBackground(qle.e(v0, 14.0f));
            Drawable background = d69Var.getBackground();
            wme M = ane.M(i);
            d69Var.setBackground(background);
            ane.j(d69Var, background, M, null, null);
            addView(d69Var, euh.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            int M2 = nm.M(60.0f);
            d69 d69Var2 = new d69(context);
            this.e = d69Var2;
            d69Var2.setAllCaps(false);
            d69Var2.setMinWidth(M2);
            d69Var2.setMinimumWidth(M2);
            d69Var2.setTextSize(1, 14.0f);
            int i2 = yle.Ai;
            ane.X(d69Var2, i2, null);
            d69Var2.setText(fj6.M0(2131744275, null));
            qw9 H0 = yle.H0(nm.M(3.0f), yle.v0(null, i2, false));
            wme g = ane.g(i2, 25);
            d69Var2.setBackground(H0);
            ane.j(d69Var2, H0, null, g, null);
            d69Var2.setTypeface(nm.o());
            l5i.a(d69Var2, 8.0f, 0.0f, 8.0f, 0.0f);
            d69Var2.setOutlineProvider(null);
            addView(d69Var2, euh.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            j1 j1Var = new j1(this, (byte) 12);
            d69Var.setOnClickListener(j1Var);
            d69Var2.setOnClickListener(j1Var);
            c(false);
        } else {
            this.f = null;
            this.e = null;
        }
        TextView textView = new TextView(context);
        this.b = textView;
        ane.X(textView, yle.A6, null);
        nu8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(euh.y());
        addView(textView, euh.i(-2.0f, -2.0f, 8388611, 71.0f, 10.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        ane.X(textView2, yle.t6, null);
        nu8.x(textView2, 1, 13.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setGravity(euh.y());
        addView(textView2, euh.i(-2.0f, -2.0f, 8388611, 71.0f, 35.0f, 21.0f, 0.0f));
        cg0 cg0Var = new cg0(context);
        this.d = cg0Var;
        cg0Var.setAspectFit(true);
        cg0Var.setLayerNum(1);
        addView(cg0Var, euh.i(48.0f, 48.0f, 8388659, 12.0f, 8.0f, 0.0f, 0.0f));
    }

    public final void a(boolean z, boolean z2, boolean z3) {
        ot otVar;
        int i;
        if (this.a && this.x != z) {
            this.x = z;
            c(z2);
            if (z3 && (otVar = this.w) != null) {
                n nVar = (n) otVar;
                st stVar = ((rt) nVar.b).d;
                juc jucVar = (juc) nVar.c;
                sp6 sp6Var = stVar.a;
                int i2 = 1;
                if (z) {
                    a(false, false, false);
                    if (sp6Var.h(jucVar.set.id) < 0) {
                        d69 d69Var = this.f;
                        if (d69Var != null) {
                            d69Var.a(true, true);
                        }
                        sp6Var.k(jucVar.set.id, jucVar);
                    } else {
                        return;
                    }
                }
                i = ((e) stVar).currentAccount;
                zz6 e0 = zz6.e0(i);
                Activity parentActivity = stVar.getParentActivity();
                if (z) {
                    i2 = 2;
                }
                e0.j2(parentActivity, jucVar, i2, stVar, false, false);
            }
        }
    }

    public final void b(juc jucVar, boolean z) {
        TLRPC.Document document;
        au5 k;
        this.h = z;
        this.s = jucVar;
        setWillNotDraw(!z);
        this.b.setText(this.s.set.title);
        TLRPC.StickerSet stickerSet = jucVar.set;
        boolean z2 = stickerSet.emojis;
        int i = stickerSet.count;
        TextView textView = this.c;
        if (z2) {
            textView.setText(fj6.G(i, "EmojiCount", new Object[0]));
        } else {
            textView.setText(fj6.G(i, "Stickers", new Object[0]));
        }
        if (jucVar instanceof luc) {
            ArrayList<TLRPC.Document> arrayList = ((luc) jucVar).documents;
            if (arrayList == null) {
                return;
            }
            long j = jucVar.set.thumb_document_id;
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
            document = jucVar.cover;
            if (document == null) {
                if (!jucVar.covers.isEmpty()) {
                    document = jucVar.covers.get(0);
                } else {
                    document = null;
                }
            }
        }
        cg0 cg0Var = this.d;
        if (document != null) {
            TLObject y = pg4.y(jucVar.set.thumbs, 90, false, null, false);
            if (y == null) {
                y = document;
            }
            tqb d = bt3.d(jucVar.set.thumbs, yle.U6, 1.0f, false);
            boolean z3 = y instanceof TLRPC.Document;
            if (z3) {
                k = au5.c(pg4.y(document.thumbs, 90, false, null, false), document);
            } else {
                k = au5.k((TLRPC.PhotoSize) y, document, jucVar.set.thumb_version);
            }
            if (z3 && (dc7.W2(document, true) || dc7.b5(document))) {
                if (d != null) {
                    cg0Var.q(au5.b(document), "50_50", d, jucVar);
                    return;
                } else {
                    cg0Var.i(au5.b(document), "50_50", k, null, 0, jucVar);
                    return;
                }
            } else if (k != null && k.p == 1) {
                cg0Var.o(k, "50_50", "tgs", d, jucVar);
                return;
            } else {
                cg0Var.o(k, "50_50", "webp", d, jucVar);
                return;
            }
        }
        cg0Var.o(null, null, "webp", null, jucVar);
    }

    public final void c(boolean z) {
        int i;
        d69 d69Var;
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
            d69 d69Var2 = this.f;
            d69 d69Var3 = this.e;
            if (z) {
                if (z2) {
                    d69Var = d69Var3;
                } else {
                    d69Var = d69Var2;
                }
                this.n = d69Var;
                d69Var2.setVisibility(0);
                d69Var3.setVisibility(0);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.r = animatorSet2;
                animatorSet2.setDuration(250L);
                AnimatorSet animatorSet3 = this.r;
                Property property = View.ALPHA;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(d69Var3, property, f2);
                Property property2 = View.SCALE_X;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(d69Var3, property2, f2);
                float[] fArr = {f2};
                Property property3 = View.SCALE_Y;
                animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(d69Var3, property3, fArr), ObjectAnimator.ofFloat(d69Var2, property, f), ObjectAnimator.ofFloat(d69Var2, property2, f), ObjectAnimator.ofFloat(d69Var2, property3, f));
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
            d69Var3.setVisibility(i);
            d69Var3.setAlpha(f2);
            d69Var3.setScaleX(f2);
            d69Var3.setScaleY(f2);
            if (!this.x) {
                i2 = 0;
            }
            d69Var2.setVisibility(i2);
            d69Var2.setAlpha(f);
            d69Var2.setScaleX(f);
            d69Var2.setScaleY(f);
        }
    }

    public juc getStickersSet() {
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
            canvas.drawLine(0.0f, getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, yle.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(64.0f) + (this.h ? 1 : 0), 1073741824));
    }

    @Override
    public void setChecked(boolean z) {
        a(z, true, true);
    }

    public void setOnCheckedChangeListener(ot otVar) {
        this.w = otVar;
    }

    @Override
    public final void toggle() {
        if (this.a) {
            setChecked(!this.x);
        }
    }
}
