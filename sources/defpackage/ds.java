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
public final class ds extends FrameLayout implements Checkable {
    public final boolean a;
    public final TextView b;
    public final TextView c;
    public final ne0 d;
    public final j09 e;
    public final j09 f;
    public boolean h;
    public Button n;
    public AnimatorSet r;
    public TLRPC.StickerSetCovered s;
    public cs w;
    public boolean x;

    public ds(Context context, boolean z) {
        super(context);
        this.a = z;
        if (z) {
            j09 j09Var = new j09(context);
            this.f = j09Var;
            this.n = j09Var;
            j09Var.setText(ue6.M0(2131754479, null));
            xtb.X(j09Var, zsb.Ji, null);
            j09Var.setProgressColor(zsb.w0(null, zsb.Ei, false));
            int i = zsb.Fi;
            int w0 = zsb.w0(null, i, false);
            zsb.w0(null, zsb.Hi, false);
            j09Var.setBackground(rsb.e(w0, 14.0f));
            Drawable background = j09Var.getBackground();
            ttb M = xtb.M(i);
            j09Var.setBackground(background);
            xtb.j(j09Var, background, M, null, null);
            addView(j09Var, rxe.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            int M2 = gl.M(60.0f);
            j09 j09Var2 = new j09(context);
            this.e = j09Var2;
            j09Var2.setAllCaps(false);
            j09Var2.setMinWidth(M2);
            j09Var2.setMinimumWidth(M2);
            j09Var2.setTextSize(1, 14.0f);
            int i2 = zsb.Ii;
            xtb.X(j09Var2, i2, null);
            j09Var2.setText(ue6.M0(2131744504, null));
            rf0 H0 = zsb.H0(gl.M(3.0f), zsb.w0(null, i2, false));
            ttb g = xtb.g(i2, 25);
            j09Var2.setBackground(H0);
            xtb.j(j09Var2, H0, null, g, null);
            j09Var2.setTypeface(gl.o());
            f8f.a(j09Var2, 8.0f, 0.0f, 8.0f, 0.0f);
            j09Var2.setOutlineProvider(null);
            addView(j09Var2, rxe.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            k1 k1Var = new k1(this, (byte) 10);
            j09Var.setOnClickListener(k1Var);
            j09Var2.setOnClickListener(k1Var);
            c(false);
        } else {
            this.f = null;
            this.e = null;
        }
        TextView textView = new TextView(context);
        this.b = textView;
        xtb.X(textView, zsb.G6, null);
        vo8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(rxe.y());
        addView(textView, rxe.i(-2.0f, -2.0f, 8388611, 71.0f, 10.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        xtb.X(textView2, zsb.z6, null);
        vo8.w(textView2, 1, 13.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setGravity(rxe.y());
        addView(textView2, rxe.i(-2.0f, -2.0f, 8388611, 71.0f, 35.0f, 21.0f, 0.0f));
        ne0 ne0Var = new ne0(context);
        this.d = ne0Var;
        ne0Var.setAspectFit(true);
        ne0Var.setLayerNum(1);
        addView(ne0Var, rxe.i(48.0f, 48.0f, 8388659, 12.0f, 8.0f, 0.0f, 0.0f));
    }

    public final void a(boolean z, boolean z2, boolean z3) {
        cs csVar;
        int i;
        if (this.a && this.x != z) {
            this.x = z;
            c(z2);
            if (z3 && (csVar = this.w) != null) {
                o oVar = (o) csVar;
                gs gsVar = ((fs) oVar.b).d;
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) oVar.c;
                fl6 fl6Var = gsVar.a;
                int i2 = 1;
                if (z) {
                    a(false, false, false);
                    if (fl6Var.h(stickerSetCovered.set.id) < 0) {
                        j09 j09Var = this.f;
                        if (j09Var != null) {
                            j09Var.a(true, true);
                        }
                        fl6Var.k(stickerSetCovered.set.id, stickerSetCovered);
                    } else {
                        return;
                    }
                }
                i = ((e) gsVar).currentAccount;
                nv6 d0 = nv6.d0(i);
                Activity parentActivity = gsVar.getParentActivity();
                if (z) {
                    i2 = 2;
                }
                d0.i2(parentActivity, stickerSetCovered, i2, gsVar, false, false);
            }
        }
    }

    public final void b(TLRPC.StickerSetCovered stickerSetCovered, boolean z) {
        TLRPC.Document document;
        iq5 k;
        this.h = z;
        this.s = stickerSetCovered;
        setWillNotDraw(!z);
        this.b.setText(this.s.set.title);
        TLRPC.StickerSet stickerSet = stickerSetCovered.set;
        boolean z2 = stickerSet.emojis;
        int i = stickerSet.count;
        TextView textView = this.c;
        if (z2) {
            textView.setText(ue6.G(i, "EmojiCount", new Object[0]));
        } else {
            textView.setText(ue6.G(i, "Stickers", new Object[0]));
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
        ne0 ne0Var = this.d;
        if (document != null) {
            TLObject x = ud4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
            if (x == null) {
                x = document;
            }
            flb d = rq3.d(stickerSetCovered.set.thumbs, zsb.a7, 1.0f, false);
            boolean z3 = x instanceof TLRPC.Document;
            if (z3) {
                k = iq5.c(ud4.x(document.thumbs, 90, false, null, false), document);
            } else {
                k = iq5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
            }
            if (z3 && (z77.K2(document, true) || z77.M4(document))) {
                if (d != null) {
                    ne0Var.q(iq5.b(document), "50_50", d, stickerSetCovered);
                    return;
                } else {
                    ne0Var.j(iq5.b(document), "50_50", k, null, 0, stickerSetCovered);
                    return;
                }
            } else if (k != null && k.p == 1) {
                ne0Var.o(k, "50_50", "tgs", d, stickerSetCovered);
                return;
            } else {
                ne0Var.o(k, "50_50", "webp", d, stickerSetCovered);
                return;
            }
        }
        ne0Var.o(null, null, "webp", null, stickerSetCovered);
    }

    public final void c(boolean z) {
        int i;
        j09 j09Var;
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
            j09 j09Var2 = this.f;
            j09 j09Var3 = this.e;
            if (z) {
                if (z2) {
                    j09Var = j09Var3;
                } else {
                    j09Var = j09Var2;
                }
                this.n = j09Var;
                j09Var2.setVisibility(0);
                j09Var3.setVisibility(0);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.r = animatorSet2;
                animatorSet2.setDuration(250L);
                AnimatorSet animatorSet3 = this.r;
                Property property = View.ALPHA;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(j09Var3, property, f2);
                Property property2 = View.SCALE_X;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(j09Var3, property2, f2);
                float[] fArr = {f2};
                Property property3 = View.SCALE_Y;
                animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(j09Var3, property3, fArr), ObjectAnimator.ofFloat(j09Var2, property, f), ObjectAnimator.ofFloat(j09Var2, property2, f), ObjectAnimator.ofFloat(j09Var2, property3, f));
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
            j09Var3.setVisibility(i);
            j09Var3.setAlpha(f2);
            j09Var3.setScaleX(f2);
            j09Var3.setScaleY(f2);
            if (!this.x) {
                i2 = 0;
            }
            j09Var2.setVisibility(i2);
            j09Var2.setAlpha(f);
            j09Var2.setScaleX(f);
            j09Var2.setScaleY(f);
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
            canvas.drawLine(0.0f, getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, zsb.j0);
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

    public void setOnCheckedChangeListener(cs csVar) {
        this.w = csVar;
    }

    @Override
    public final void toggle() {
        if (this.a) {
            setChecked(!this.x);
        }
    }
}
