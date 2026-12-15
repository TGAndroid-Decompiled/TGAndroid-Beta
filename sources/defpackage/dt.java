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
    public final c59 e;
    public final c59 f;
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
            c59 c59Var = new c59(context);
            this.f = c59Var;
            this.n = c59Var;
            c59Var.setText(ki6.M0(2131754479, null));
            izb.X(c59Var, gyb.Bi, null);
            c59Var.setProgressColor(gyb.v0(null, gyb.wi, false));
            int i = gyb.xi;
            int v0 = gyb.v0(null, i, false);
            gyb.v0(null, gyb.zi, false);
            c59Var.setBackground(yxb.e(v0, 14.0f));
            Drawable background = c59Var.getBackground();
            ezb M = izb.M(i);
            c59Var.setBackground(background);
            izb.j(c59Var, background, M, null, null);
            addView(c59Var, l3f.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            int M2 = bm.M(60.0f);
            c59 c59Var2 = new c59(context);
            this.e = c59Var2;
            c59Var2.setAllCaps(false);
            c59Var2.setMinWidth(M2);
            c59Var2.setMinimumWidth(M2);
            c59Var2.setTextSize(1, 14.0f);
            int i2 = gyb.Ai;
            izb.X(c59Var2, i2, null);
            c59Var2.setText(ki6.M0(2131744415, null));
            zv9 G0 = gyb.G0(bm.M(3.0f), gyb.v0(null, i2, false));
            ezb g = izb.g(i2, 25);
            c59Var2.setBackground(G0);
            izb.j(c59Var2, G0, null, g, null);
            c59Var2.setTypeface(bm.o());
            aef.a(c59Var2, 8.0f, 0.0f, 8.0f, 0.0f);
            c59Var2.setOutlineProvider(null);
            addView(c59Var2, l3f.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            k1 k1Var = new k1(this, (byte) 11);
            c59Var.setOnClickListener(k1Var);
            c59Var2.setOnClickListener(k1Var);
            c(false);
        } else {
            this.f = null;
            this.e = null;
        }
        TextView textView = new TextView(context);
        this.b = textView;
        izb.X(textView, gyb.A6, null);
        ft8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(l3f.y());
        addView(textView, l3f.i(-2.0f, -2.0f, 8388611, 71.0f, 10.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        izb.X(textView2, gyb.t6, null);
        ft8.x(textView2, 1, 13.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setGravity(l3f.y());
        addView(textView2, l3f.i(-2.0f, -2.0f, 8388611, 71.0f, 35.0f, 21.0f, 0.0f));
        mf0 mf0Var = new mf0(context);
        this.d = mf0Var;
        mf0Var.setAspectFit(true);
        mf0Var.setLayerNum(1);
        addView(mf0Var, l3f.i(48.0f, 48.0f, 8388659, 12.0f, 8.0f, 0.0f, 0.0f));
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
                wo6 wo6Var = gtVar.a;
                int i2 = 1;
                if (z) {
                    a(false, false, false);
                    if (wo6Var.h(stickerSetCovered.set.id) < 0) {
                        c59 c59Var = this.f;
                        if (c59Var != null) {
                            c59Var.a(true, true);
                        }
                        wo6Var.k(stickerSetCovered.set.id, stickerSetCovered);
                    } else {
                        return;
                    }
                }
                i = ((e) gtVar).currentAccount;
                sy6 d0 = sy6.d0(i);
                Activity parentActivity = gtVar.getParentActivity();
                if (z) {
                    i2 = 2;
                }
                d0.i2(parentActivity, stickerSetCovered, i2, gtVar, false, false);
            }
        }
    }

    public final void b(TLRPC.StickerSetCovered stickerSetCovered, boolean z) {
        TLRPC.Document document;
        vt5 k;
        this.h = z;
        this.s = stickerSetCovered;
        setWillNotDraw(!z);
        this.b.setText(this.s.set.title);
        TLRPC.StickerSet stickerSet = stickerSetCovered.set;
        boolean z2 = stickerSet.emojis;
        int i = stickerSet.count;
        TextView textView = this.c;
        if (z2) {
            textView.setText(ki6.G(i, "EmojiCount", new Object[0]));
        } else {
            textView.setText(ki6.G(i, "Stickers", new Object[0]));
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
            TLObject x = xf4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
            if (x == null) {
                x = document;
            }
            nqb d = ls3.d(stickerSetCovered.set.thumbs, gyb.U6, 1.0f, false);
            boolean z3 = x instanceof TLRPC.Document;
            if (z3) {
                k = vt5.c(xf4.x(document.thumbs, 90, false, null, false), document);
            } else {
                k = vt5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
            }
            if (z3 && (db7.M2(document, true) || db7.P4(document))) {
                if (d != null) {
                    mf0Var.q(vt5.b(document), "50_50", d, stickerSetCovered);
                    return;
                } else {
                    mf0Var.j(vt5.b(document), "50_50", k, null, 0, stickerSetCovered);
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
        c59 c59Var;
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
            c59 c59Var2 = this.f;
            c59 c59Var3 = this.e;
            if (z) {
                if (z2) {
                    c59Var = c59Var3;
                } else {
                    c59Var = c59Var2;
                }
                this.n = c59Var;
                c59Var2.setVisibility(0);
                c59Var3.setVisibility(0);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.r = animatorSet2;
                animatorSet2.setDuration(250L);
                AnimatorSet animatorSet3 = this.r;
                Property property = View.ALPHA;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(c59Var3, property, f2);
                Property property2 = View.SCALE_X;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(c59Var3, property2, f2);
                float[] fArr = {f2};
                Property property3 = View.SCALE_Y;
                animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(c59Var3, property3, fArr), ObjectAnimator.ofFloat(c59Var2, property, f), ObjectAnimator.ofFloat(c59Var2, property2, f), ObjectAnimator.ofFloat(c59Var2, property3, f));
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
            c59Var3.setVisibility(i);
            c59Var3.setAlpha(f2);
            c59Var3.setScaleX(f2);
            c59Var3.setScaleY(f2);
            if (!this.x) {
                i2 = 0;
            }
            c59Var2.setVisibility(i2);
            c59Var2.setAlpha(f);
            c59Var2.setScaleX(f);
            c59Var2.setScaleY(f);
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
            canvas.drawLine(0.0f, getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, gyb.h0);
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
