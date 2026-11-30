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
public final class es extends FrameLayout implements Checkable {
    public final boolean a;
    public final TextView b;
    public final TextView c;
    public final de0 d;
    public final ay8 e;
    public final ay8 f;
    public boolean h;
    public Button n;
    public AnimatorSet r;
    public TLRPC.StickerSetCovered s;
    public ds w;
    public boolean x;

    public es(Context context, boolean z) {
        super(context);
        this.a = z;
        if (z) {
            ay8 ay8Var = new ay8(context);
            this.f = ay8Var;
            this.n = ay8Var;
            ay8Var.setText(sc6.M0(2131754479, null));
            nrb.X(ay8Var, pqb.Ji, null);
            ay8Var.setProgressColor(pqb.w0(null, pqb.Ei, false));
            int i = pqb.Fi;
            int w0 = pqb.w0(null, i, false);
            pqb.w0(null, pqb.Hi, false);
            ay8Var.setBackground(gqb.e(w0, 14.0f));
            Drawable background = ay8Var.getBackground();
            jrb M = nrb.M(i);
            ay8Var.setBackground(background);
            nrb.j(ay8Var, background, M, null, null);
            addView(ay8Var, que.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            int M2 = gl.M(60.0f);
            ay8 ay8Var2 = new ay8(context);
            this.e = ay8Var2;
            ay8Var2.setAllCaps(false);
            ay8Var2.setMinWidth(M2);
            ay8Var2.setMinimumWidth(M2);
            ay8Var2.setTextSize(1, 14.0f);
            int i2 = pqb.Ii;
            nrb.X(ay8Var2, i2, null);
            ay8Var2.setText(sc6.M0(2131744504, null));
            hf0 H0 = pqb.H0(gl.M(3.0f), pqb.w0(null, i2, false));
            jrb g = nrb.g(i2, 25);
            ay8Var2.setBackground(H0);
            nrb.j(ay8Var2, H0, null, g, null);
            ay8Var2.setTypeface(gl.o());
            k5f.a(ay8Var2, 8.0f, 0.0f, 8.0f, 0.0f);
            ay8Var2.setOutlineProvider(null);
            addView(ay8Var2, que.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            k1 k1Var = new k1(this, (byte) 10);
            ay8Var.setOnClickListener(k1Var);
            ay8Var2.setOnClickListener(k1Var);
            c(false);
        } else {
            this.f = null;
            this.e = null;
        }
        TextView textView = new TextView(context);
        this.b = textView;
        nrb.X(textView, pqb.G6, null);
        km8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(que.y());
        addView(textView, que.i(-2.0f, -2.0f, 8388611, 71.0f, 10.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        nrb.X(textView2, pqb.z6, null);
        km8.w(textView2, 1, 13.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setGravity(que.y());
        addView(textView2, que.i(-2.0f, -2.0f, 8388611, 71.0f, 35.0f, 21.0f, 0.0f));
        de0 de0Var = new de0(context);
        this.d = de0Var;
        de0Var.setAspectFit(true);
        de0Var.setLayerNum(1);
        addView(de0Var, que.i(48.0f, 48.0f, 8388659, 12.0f, 8.0f, 0.0f, 0.0f));
    }

    public final void a(boolean z, boolean z2, boolean z3) {
        ds dsVar;
        int i;
        if (this.a && this.x != z) {
            this.x = z;
            c(z2);
            if (z3 && (dsVar = this.w) != null) {
                o oVar = (o) dsVar;
                hs hsVar = ((gs) oVar.b).d;
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) oVar.c;
                ej6 ej6Var = hsVar.a;
                int i2 = 1;
                if (z) {
                    a(false, false, false);
                    if (ej6Var.h(stickerSetCovered.set.id) < 0) {
                        ay8 ay8Var = this.f;
                        if (ay8Var != null) {
                            ay8Var.a(true, true);
                        }
                        ej6Var.k(stickerSetCovered.set.id, stickerSetCovered);
                    } else {
                        return;
                    }
                }
                i = ((e) hsVar).currentAccount;
                ot6 d0 = ot6.d0(i);
                Activity parentActivity = hsVar.getParentActivity();
                if (z) {
                    i2 = 2;
                }
                d0.i2(parentActivity, stickerSetCovered, i2, hsVar, false, false);
            }
        }
    }

    public final void b(TLRPC.StickerSetCovered stickerSetCovered, boolean z) {
        TLRPC.Document document;
        io5 k;
        this.h = z;
        this.s = stickerSetCovered;
        setWillNotDraw(!z);
        this.b.setText(this.s.set.title);
        TLRPC.StickerSet stickerSet = stickerSetCovered.set;
        boolean z2 = stickerSet.emojis;
        int i = stickerSet.count;
        TextView textView = this.c;
        if (z2) {
            textView.setText(sc6.G(i, "EmojiCount", new Object[0]));
        } else {
            textView.setText(sc6.G(i, "Stickers", new Object[0]));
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
        de0 de0Var = this.d;
        if (document != null) {
            TLObject x = tc4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
            if (x == null) {
                x = document;
            }
            wib d = vp3.d(stickerSetCovered.set.thumbs, pqb.a7, 1.0f, false);
            boolean z3 = x instanceof TLRPC.Document;
            if (z3) {
                k = io5.c(tc4.x(document.thumbs, 90, false, null, false), document);
            } else {
                k = io5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
            }
            if (z3 && (y57.K2(document, true) || y57.M4(document))) {
                if (d != null) {
                    de0Var.q(io5.b(document), "50_50", d, stickerSetCovered);
                    return;
                } else {
                    de0Var.j(io5.b(document), "50_50", k, null, 0, stickerSetCovered);
                    return;
                }
            } else if (k != null && k.p == 1) {
                de0Var.o(k, "50_50", "tgs", d, stickerSetCovered);
                return;
            } else {
                de0Var.o(k, "50_50", "webp", d, stickerSetCovered);
                return;
            }
        }
        de0Var.o(null, null, "webp", null, stickerSetCovered);
    }

    public final void c(boolean z) {
        int i;
        ay8 ay8Var;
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
            ay8 ay8Var2 = this.f;
            ay8 ay8Var3 = this.e;
            if (z) {
                if (z2) {
                    ay8Var = ay8Var3;
                } else {
                    ay8Var = ay8Var2;
                }
                this.n = ay8Var;
                ay8Var2.setVisibility(0);
                ay8Var3.setVisibility(0);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.r = animatorSet2;
                animatorSet2.setDuration(250L);
                AnimatorSet animatorSet3 = this.r;
                Property property = View.ALPHA;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ay8Var3, property, f2);
                Property property2 = View.SCALE_X;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ay8Var3, property2, f2);
                float[] fArr = {f2};
                Property property3 = View.SCALE_Y;
                animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(ay8Var3, property3, fArr), ObjectAnimator.ofFloat(ay8Var2, property, f), ObjectAnimator.ofFloat(ay8Var2, property2, f), ObjectAnimator.ofFloat(ay8Var2, property3, f));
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
            ay8Var3.setVisibility(i);
            ay8Var3.setAlpha(f2);
            ay8Var3.setScaleX(f2);
            ay8Var3.setScaleY(f2);
            if (!this.x) {
                i2 = 0;
            }
            ay8Var2.setVisibility(i2);
            ay8Var2.setAlpha(f);
            ay8Var2.setScaleX(f);
            ay8Var2.setScaleY(f);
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
            canvas.drawLine(0.0f, getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, pqb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(64.0f) + (this.h ? 1 : 0), 1073741824));
    }

    @Override
    public void setChecked(boolean z) {
        a(z, true, true);
    }

    public void setOnCheckedChangeListener(ds dsVar) {
        this.w = dsVar;
    }

    @Override
    public final void toggle() {
        if (this.a) {
            setChecked(!this.x);
        }
    }
}
