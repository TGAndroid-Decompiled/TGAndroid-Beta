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
    public final md9 e;
    public final md9 f;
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
            md9 md9Var = new md9(context);
            this.f = md9Var;
            this.n = md9Var;
            md9Var.setText(xo6.M0(2131754479, null));
            n9c.X(md9Var, l8c.Bi, null);
            md9Var.setProgressColor(l8c.v0(null, l8c.wi, false));
            int i = l8c.xi;
            int v0 = l8c.v0(null, i, false);
            l8c.v0(null, l8c.zi, false);
            md9Var.setBackground(d8c.e(v0, 14.0f));
            Drawable background = md9Var.getBackground();
            j9c M = n9c.M(i);
            md9Var.setBackground(background);
            n9c.j(md9Var, background, M, null, null);
            addView(md9Var, mgf.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            int M2 = cn.M(60.0f);
            md9 md9Var2 = new md9(context);
            this.e = md9Var2;
            md9Var2.setAllCaps(false);
            md9Var2.setMinWidth(M2);
            md9Var2.setMinimumWidth(M2);
            md9Var2.setTextSize(1, 14.0f);
            int i2 = l8c.Ai;
            n9c.X(md9Var2, i2, null);
            md9Var2.setText(xo6.M0(2131744305, null));
            l4a H0 = l8c.H0(cn.M(3.0f), l8c.v0(null, i2, false));
            j9c g = n9c.g(i2, 25);
            md9Var2.setBackground(H0);
            n9c.j(md9Var2, H0, null, g, null);
            md9Var2.setTypeface(cn.o());
            jrf.a(md9Var2, 8.0f, 0.0f, 8.0f, 0.0f);
            md9Var2.setOutlineProvider(null);
            addView(md9Var2, mgf.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            j1 j1Var = new j1(this, (byte) 12);
            md9Var.setOnClickListener(j1Var);
            md9Var2.setOnClickListener(j1Var);
            c(false);
        } else {
            this.f = null;
            this.e = null;
        }
        TextView textView = new TextView(context);
        this.b = textView;
        n9c.X(textView, l8c.A6, null);
        j19.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(mgf.y());
        addView(textView, mgf.i(-2.0f, -2.0f, 8388611, 71.0f, 10.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        n9c.X(textView2, l8c.t6, null);
        j19.x(textView2, 1, 13.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setGravity(mgf.y());
        addView(textView2, mgf.i(-2.0f, -2.0f, 8388611, 71.0f, 35.0f, 21.0f, 0.0f));
        yg0 yg0Var = new yg0(context);
        this.d = yg0Var;
        yg0Var.setAspectFit(true);
        yg0Var.setLayerNum(1);
        addView(yg0Var, mgf.i(48.0f, 48.0f, 8388659, 12.0f, 8.0f, 0.0f, 0.0f));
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
                mv6 mv6Var = iuVar.a;
                int i2 = 1;
                if (z) {
                    a(false, false, false);
                    if (mv6Var.h(stickerSetCovered.set.id) < 0) {
                        md9 md9Var = this.f;
                        if (md9Var != null) {
                            md9Var.a(true, true);
                        }
                        mv6Var.k(stickerSetCovered.set.id, stickerSetCovered);
                    } else {
                        return;
                    }
                }
                i = ((e) iuVar).currentAccount;
                x57 e0 = x57.e0(i);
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
        xz5 k;
        this.h = z;
        this.s = stickerSetCovered;
        setWillNotDraw(!z);
        this.b.setText(this.s.set.title);
        TLRPC.StickerSet stickerSet = stickerSetCovered.set;
        boolean z2 = stickerSet.emojis;
        int i = stickerSet.count;
        TextView textView = this.c;
        if (z2) {
            textView.setText(xo6.G(i, "EmojiCount", new Object[0]));
        } else {
            textView.setText(xo6.G(i, "Stickers", new Object[0]));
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
            TLObject y = ok4.y(stickerSetCovered.set.thumbs, 90, false, null, false);
            if (y == null) {
                y = document;
            }
            q0c d = hw3.d(stickerSetCovered.set.thumbs, l8c.U6, 1.0f, false);
            boolean z3 = y instanceof TLRPC.Document;
            if (z3) {
                k = xz5.c(ok4.y(document.thumbs, 90, false, null, false), document);
            } else {
                k = xz5.k((TLRPC.PhotoSize) y, document, stickerSetCovered.set.thumb_version);
            }
            if (z3 && (fi7.U2(document, true) || fi7.Z4(document))) {
                if (d != null) {
                    yg0Var.q(xz5.b(document), "50_50", d, stickerSetCovered);
                    return;
                } else {
                    yg0Var.j(xz5.b(document), "50_50", k, null, 0, stickerSetCovered);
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
        md9 md9Var;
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
            md9 md9Var2 = this.f;
            md9 md9Var3 = this.e;
            if (z) {
                if (z2) {
                    md9Var = md9Var3;
                } else {
                    md9Var = md9Var2;
                }
                this.n = md9Var;
                md9Var2.setVisibility(0);
                md9Var3.setVisibility(0);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.r = animatorSet2;
                animatorSet2.setDuration(250L);
                AnimatorSet animatorSet3 = this.r;
                Property property = View.ALPHA;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(md9Var3, property, f2);
                Property property2 = View.SCALE_X;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(md9Var3, property2, f2);
                float[] fArr = {f2};
                Property property3 = View.SCALE_Y;
                animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(md9Var3, property3, fArr), ObjectAnimator.ofFloat(md9Var2, property, f), ObjectAnimator.ofFloat(md9Var2, property2, f), ObjectAnimator.ofFloat(md9Var2, property3, f));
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
            md9Var3.setVisibility(i);
            md9Var3.setAlpha(f2);
            md9Var3.setScaleX(f2);
            md9Var3.setScaleY(f2);
            if (!this.x) {
                i2 = 0;
            }
            md9Var2.setVisibility(i2);
            md9Var2.setAlpha(f);
            md9Var2.setScaleX(f);
            md9Var2.setScaleY(f);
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
            canvas.drawLine(0.0f, getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, l8c.h0);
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
