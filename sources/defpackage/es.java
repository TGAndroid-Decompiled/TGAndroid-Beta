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
    public final jz8 e;
    public final jz8 f;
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
            jz8 jz8Var = new jz8(context);
            this.f = jz8Var;
            this.n = jz8Var;
            jz8Var.setText(xd6.M0(2131754479, null));
            vsb.X(jz8Var, xrb.Ji, null);
            jz8Var.setProgressColor(xrb.w0(null, xrb.Ei, false));
            int i = xrb.Fi;
            int w0 = xrb.w0(null, i, false);
            xrb.w0(null, xrb.Hi, false);
            jz8Var.setBackground(prb.e(w0, 14.0f));
            Drawable background = jz8Var.getBackground();
            rsb M = vsb.M(i);
            jz8Var.setBackground(background);
            vsb.j(jz8Var, background, M, null, null);
            addView(jz8Var, rwe.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            int M2 = hl.M(60.0f);
            jz8 jz8Var2 = new jz8(context);
            this.e = jz8Var2;
            jz8Var2.setAllCaps(false);
            jz8Var2.setMinWidth(M2);
            jz8Var2.setMinimumWidth(M2);
            jz8Var2.setTextSize(1, 14.0f);
            int i2 = xrb.Ii;
            vsb.X(jz8Var2, i2, null);
            jz8Var2.setText(xd6.M0(2131744504, null));
            hf0 H0 = xrb.H0(hl.M(3.0f), xrb.w0(null, i2, false));
            rsb g = vsb.g(i2, 25);
            jz8Var2.setBackground(H0);
            vsb.j(jz8Var2, H0, null, g, null);
            jz8Var2.setTypeface(hl.o());
            d7f.a(jz8Var2, 8.0f, 0.0f, 8.0f, 0.0f);
            jz8Var2.setOutlineProvider(null);
            addView(jz8Var2, rwe.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            k1 k1Var = new k1(this, (byte) 10);
            jz8Var.setOnClickListener(k1Var);
            jz8Var2.setOnClickListener(k1Var);
            c(false);
        } else {
            this.f = null;
            this.e = null;
        }
        TextView textView = new TextView(context);
        this.b = textView;
        vsb.X(textView, xrb.G6, null);
        tn8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(rwe.y());
        addView(textView, rwe.i(-2.0f, -2.0f, 8388611, 71.0f, 10.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        vsb.X(textView2, xrb.z6, null);
        tn8.w(textView2, 1, 13.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setGravity(rwe.y());
        addView(textView2, rwe.i(-2.0f, -2.0f, 8388611, 71.0f, 35.0f, 21.0f, 0.0f));
        de0 de0Var = new de0(context);
        this.d = de0Var;
        de0Var.setAspectFit(true);
        de0Var.setLayerNum(1);
        addView(de0Var, rwe.i(48.0f, 48.0f, 8388659, 12.0f, 8.0f, 0.0f, 0.0f));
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
                ik6 ik6Var = hsVar.a;
                int i2 = 1;
                if (z) {
                    a(false, false, false);
                    if (ik6Var.h(stickerSetCovered.set.id) < 0) {
                        jz8 jz8Var = this.f;
                        if (jz8Var != null) {
                            jz8Var.a(true, true);
                        }
                        ik6Var.k(stickerSetCovered.set.id, stickerSetCovered);
                    } else {
                        return;
                    }
                }
                i = ((e) hsVar).currentAccount;
                qu6 d0 = qu6.d0(i);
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
        mp5 k;
        this.h = z;
        this.s = stickerSetCovered;
        setWillNotDraw(!z);
        this.b.setText(this.s.set.title);
        TLRPC.StickerSet stickerSet = stickerSetCovered.set;
        boolean z2 = stickerSet.emojis;
        int i = stickerSet.count;
        TextView textView = this.c;
        if (z2) {
            textView.setText(xd6.G(i, "EmojiCount", new Object[0]));
        } else {
            textView.setText(xd6.G(i, "Stickers", new Object[0]));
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
            TLObject x = zc4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
            if (x == null) {
                x = document;
            }
            dkb d = yp3.d(stickerSetCovered.set.thumbs, xrb.a7, 1.0f, false);
            boolean z3 = x instanceof TLRPC.Document;
            if (z3) {
                k = mp5.c(zc4.x(document.thumbs, 90, false, null, false), document);
            } else {
                k = mp5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
            }
            if (z3 && (a77.K2(document, true) || a77.M4(document))) {
                if (d != null) {
                    de0Var.q(mp5.b(document), "50_50", d, stickerSetCovered);
                    return;
                } else {
                    de0Var.j(mp5.b(document), "50_50", k, null, 0, stickerSetCovered);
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
        jz8 jz8Var;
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
            jz8 jz8Var2 = this.f;
            jz8 jz8Var3 = this.e;
            if (z) {
                if (z2) {
                    jz8Var = jz8Var3;
                } else {
                    jz8Var = jz8Var2;
                }
                this.n = jz8Var;
                jz8Var2.setVisibility(0);
                jz8Var3.setVisibility(0);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.r = animatorSet2;
                animatorSet2.setDuration(250L);
                AnimatorSet animatorSet3 = this.r;
                Property property = View.ALPHA;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(jz8Var3, property, f2);
                Property property2 = View.SCALE_X;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(jz8Var3, property2, f2);
                float[] fArr = {f2};
                Property property3 = View.SCALE_Y;
                animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(jz8Var3, property3, fArr), ObjectAnimator.ofFloat(jz8Var2, property, f), ObjectAnimator.ofFloat(jz8Var2, property2, f), ObjectAnimator.ofFloat(jz8Var2, property3, f));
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
            jz8Var3.setVisibility(i);
            jz8Var3.setAlpha(f2);
            jz8Var3.setScaleX(f2);
            jz8Var3.setScaleY(f2);
            if (!this.x) {
                i2 = 0;
            }
            jz8Var2.setVisibility(i2);
            jz8Var2.setAlpha(f);
            jz8Var2.setScaleX(f);
            jz8Var2.setScaleY(f);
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
            canvas.drawLine(0.0f, getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, xrb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(64.0f) + (this.h ? 1 : 0), 1073741824));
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
