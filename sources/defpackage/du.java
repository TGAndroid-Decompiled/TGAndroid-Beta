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
public final class du extends FrameLayout implements Checkable {
    public final boolean a;
    public final TextView b;
    public final TextView c;
    public final vg0 d;
    public final id9 e;
    public final id9 f;
    public boolean h;
    public Button n;
    public AnimatorSet r;
    public TLRPC.StickerSetCovered s;
    public cu w;
    public boolean x;

    public du(Context context, boolean z) {
        super(context);
        this.a = z;
        if (z) {
            id9 id9Var = new id9(context);
            this.f = id9Var;
            this.n = id9Var;
            id9Var.setText(qo6.M0(2131754479, null));
            qsd.X(id9Var, ord.Bi, null);
            id9Var.setProgressColor(ord.v0(null, ord.wi, false));
            int i = ord.xi;
            int v0 = ord.v0(null, i, false);
            ord.v0(null, ord.zi, false);
            id9Var.setBackground(grd.e(v0, 14.0f));
            Drawable background = id9Var.getBackground();
            msd M = qsd.M(i);
            id9Var.setBackground(background);
            qsd.j(id9Var, background, M, null, null);
            addView(id9Var, tzg.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            int M2 = an.M(60.0f);
            id9 id9Var2 = new id9(context);
            this.e = id9Var2;
            id9Var2.setAllCaps(false);
            id9Var2.setMinWidth(M2);
            id9Var2.setMinimumWidth(M2);
            id9Var2.setTextSize(1, 14.0f);
            int i2 = ord.Ai;
            qsd.X(id9Var2, i2, null);
            id9Var2.setText(qo6.M0(2131744308, null));
            e4a H0 = ord.H0(an.M(3.0f), ord.v0(null, i2, false));
            msd g = qsd.g(i2, 25);
            id9Var2.setBackground(H0);
            qsd.j(id9Var2, H0, null, g, null);
            id9Var2.setTypeface(an.o());
            vah.a(id9Var2, 8.0f, 0.0f, 8.0f, 0.0f);
            id9Var2.setOutlineProvider(null);
            addView(id9Var2, tzg.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            j1 j1Var = new j1(this, (byte) 12);
            id9Var.setOnClickListener(j1Var);
            id9Var2.setOnClickListener(j1Var);
            c(false);
        } else {
            this.f = null;
            this.e = null;
        }
        TextView textView = new TextView(context);
        this.b = textView;
        qsd.X(textView, ord.A6, null);
        g19.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(tzg.y());
        addView(textView, tzg.i(-2.0f, -2.0f, 8388611, 71.0f, 10.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        qsd.X(textView2, ord.t6, null);
        g19.x(textView2, 1, 13.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setGravity(tzg.y());
        addView(textView2, tzg.i(-2.0f, -2.0f, 8388611, 71.0f, 35.0f, 21.0f, 0.0f));
        vg0 vg0Var = new vg0(context);
        this.d = vg0Var;
        vg0Var.setAspectFit(true);
        vg0Var.setLayerNum(1);
        addView(vg0Var, tzg.i(48.0f, 48.0f, 8388659, 12.0f, 8.0f, 0.0f, 0.0f));
    }

    public final void a(boolean z, boolean z2, boolean z3) {
        cu cuVar;
        int i;
        if (this.a && this.x != z) {
            this.x = z;
            c(z2);
            if (z3 && (cuVar = this.w) != null) {
                n nVar = (n) cuVar;
                gu guVar = ((fu) nVar.b).d;
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) nVar.c;
                fv6 fv6Var = guVar.a;
                int i2 = 1;
                if (z) {
                    a(false, false, false);
                    if (fv6Var.h(stickerSetCovered.set.id) < 0) {
                        id9 id9Var = this.f;
                        if (id9Var != null) {
                            id9Var.a(true, true);
                        }
                        fv6Var.k(stickerSetCovered.set.id, stickerSetCovered);
                    } else {
                        return;
                    }
                }
                i = ((e) guVar).currentAccount;
                q57 e0 = q57.e0(i);
                Activity parentActivity = guVar.getParentActivity();
                if (z) {
                    i2 = 2;
                }
                e0.j2(parentActivity, stickerSetCovered, i2, guVar, false, false);
            }
        }
    }

    public final void b(TLRPC.StickerSetCovered stickerSetCovered, boolean z) {
        TLRPC.Document document;
        oz5 k;
        this.h = z;
        this.s = stickerSetCovered;
        setWillNotDraw(!z);
        this.b.setText(this.s.set.title);
        TLRPC.StickerSet stickerSet = stickerSetCovered.set;
        boolean z2 = stickerSet.emojis;
        int i = stickerSet.count;
        TextView textView = this.c;
        if (z2) {
            textView.setText(qo6.G(i, "EmojiCount", new Object[0]));
        } else {
            textView.setText(qo6.G(i, "Stickers", new Object[0]));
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
        vg0 vg0Var = this.d;
        if (document != null) {
            TLObject y = hk4.y(stickerSetCovered.set.thumbs, 90, false, null, false);
            if (y == null) {
                y = document;
            }
            j0c d = bw3.d(stickerSetCovered.set.thumbs, ord.U6, 1.0f, false);
            boolean z3 = y instanceof TLRPC.Document;
            if (z3) {
                k = oz5.c(hk4.y(document.thumbs, 90, false, null, false), document);
            } else {
                k = oz5.k((TLRPC.PhotoSize) y, document, stickerSetCovered.set.thumb_version);
            }
            if (z3 && (vh7.U2(document, true) || vh7.Z4(document))) {
                if (d != null) {
                    vg0Var.q(oz5.b(document), "50_50", d, stickerSetCovered);
                    return;
                } else {
                    vg0Var.j(oz5.b(document), "50_50", k, null, 0, stickerSetCovered);
                    return;
                }
            } else if (k != null && k.p == 1) {
                vg0Var.o(k, "50_50", "tgs", d, stickerSetCovered);
                return;
            } else {
                vg0Var.o(k, "50_50", "webp", d, stickerSetCovered);
                return;
            }
        }
        vg0Var.o(null, null, "webp", null, stickerSetCovered);
    }

    public final void c(boolean z) {
        int i;
        id9 id9Var;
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
            id9 id9Var2 = this.f;
            id9 id9Var3 = this.e;
            if (z) {
                if (z2) {
                    id9Var = id9Var3;
                } else {
                    id9Var = id9Var2;
                }
                this.n = id9Var;
                id9Var2.setVisibility(0);
                id9Var3.setVisibility(0);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.r = animatorSet2;
                animatorSet2.setDuration(250L);
                AnimatorSet animatorSet3 = this.r;
                Property property = View.ALPHA;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(id9Var3, property, f2);
                Property property2 = View.SCALE_X;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(id9Var3, property2, f2);
                float[] fArr = {f2};
                Property property3 = View.SCALE_Y;
                animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(id9Var3, property3, fArr), ObjectAnimator.ofFloat(id9Var2, property, f), ObjectAnimator.ofFloat(id9Var2, property2, f), ObjectAnimator.ofFloat(id9Var2, property3, f));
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
            id9Var3.setVisibility(i);
            id9Var3.setAlpha(f2);
            id9Var3.setScaleX(f2);
            id9Var3.setScaleY(f2);
            if (!this.x) {
                i2 = 0;
            }
            id9Var2.setVisibility(i2);
            id9Var2.setAlpha(f);
            id9Var2.setScaleX(f);
            id9Var2.setScaleY(f);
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
            canvas.drawLine(0.0f, getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, ord.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(64.0f) + (this.h ? 1 : 0), 1073741824));
    }

    @Override
    public void setChecked(boolean z) {
        a(z, true, true);
    }

    public void setOnCheckedChangeListener(cu cuVar) {
        this.w = cuVar;
    }

    @Override
    public final void toggle() {
        if (this.a) {
            setChecked(!this.x);
        }
    }
}
