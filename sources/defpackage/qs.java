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
public final class qs extends FrameLayout implements Checkable {
    public final boolean a;
    public final TextView b;
    public final TextView c;
    public final af0 d;
    public final d19 e;
    public final d19 f;
    public boolean h;
    public Button n;
    public AnimatorSet r;
    public TLRPC.StickerSetCovered s;
    public ps w;
    public boolean x;

    public qs(Context context, boolean z) {
        super(context);
        this.a = z;
        if (z) {
            d19 d19Var = new d19(context);
            this.f = d19Var;
            this.n = d19Var;
            d19Var.setText(of6.M0(2131754479, null));
            uub.X(d19Var, wtb.Ji, null);
            d19Var.setProgressColor(wtb.w0(null, wtb.Ei, false));
            int i = wtb.Fi;
            int w0 = wtb.w0(null, i, false);
            wtb.w0(null, wtb.Hi, false);
            d19Var.setBackground(ntb.e(w0, 14.0f));
            Drawable background = d19Var.getBackground();
            qub M = uub.M(i);
            d19Var.setBackground(background);
            uub.j(d19Var, background, M, null, null);
            addView(d19Var, sye.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            int M2 = ol.M(60.0f);
            d19 d19Var2 = new d19(context);
            this.e = d19Var2;
            d19Var2.setAllCaps(false);
            d19Var2.setMinWidth(M2);
            d19Var2.setMinimumWidth(M2);
            d19Var2.setTextSize(1, 14.0f);
            int i2 = wtb.Ii;
            uub.X(d19Var2, i2, null);
            d19Var2.setText(of6.M0(2131744498, null));
            eg0 H0 = wtb.H0(ol.M(3.0f), wtb.w0(null, i2, false));
            qub g = uub.g(i2, 25);
            d19Var2.setBackground(H0);
            uub.j(d19Var2, H0, null, g, null);
            d19Var2.setTypeface(ol.o());
            i9f.a(d19Var2, 8.0f, 0.0f, 8.0f, 0.0f);
            d19Var2.setOutlineProvider(null);
            addView(d19Var2, sye.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            k1 k1Var = new k1(this, (byte) 10);
            d19Var.setOnClickListener(k1Var);
            d19Var2.setOnClickListener(k1Var);
            c(false);
        } else {
            this.f = null;
            this.e = null;
        }
        TextView textView = new TextView(context);
        this.b = textView;
        uub.X(textView, wtb.G6, null);
        np8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(sye.y());
        addView(textView, sye.i(-2.0f, -2.0f, 8388611, 71.0f, 10.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        uub.X(textView2, wtb.z6, null);
        np8.w(textView2, 1, 13.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setGravity(sye.y());
        addView(textView2, sye.i(-2.0f, -2.0f, 8388611, 71.0f, 35.0f, 21.0f, 0.0f));
        af0 af0Var = new af0(context);
        this.d = af0Var;
        af0Var.setAspectFit(true);
        af0Var.setLayerNum(1);
        addView(af0Var, sye.i(48.0f, 48.0f, 8388659, 12.0f, 8.0f, 0.0f, 0.0f));
    }

    public final void a(boolean z, boolean z2, boolean z3) {
        ps psVar;
        int i;
        if (this.a && this.x != z) {
            this.x = z;
            c(z2);
            if (z3 && (psVar = this.w) != null) {
                o oVar = (o) psVar;
                ts tsVar = ((ss) oVar.b).d;
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) oVar.c;
                zl6 zl6Var = tsVar.a;
                int i2 = 1;
                if (z) {
                    a(false, false, false);
                    if (zl6Var.h(stickerSetCovered.set.id) < 0) {
                        d19 d19Var = this.f;
                        if (d19Var != null) {
                            d19Var.a(true, true);
                        }
                        zl6Var.k(stickerSetCovered.set.id, stickerSetCovered);
                    } else {
                        return;
                    }
                }
                i = ((e) tsVar).currentAccount;
                gw6 d0 = gw6.d0(i);
                Activity parentActivity = tsVar.getParentActivity();
                if (z) {
                    i2 = 2;
                }
                d0.i2(parentActivity, stickerSetCovered, i2, tsVar, false, false);
            }
        }
    }

    public final void b(TLRPC.StickerSetCovered stickerSetCovered, boolean z) {
        TLRPC.Document document;
        cr5 k;
        this.h = z;
        this.s = stickerSetCovered;
        setWillNotDraw(!z);
        this.b.setText(this.s.set.title);
        TLRPC.StickerSet stickerSet = stickerSetCovered.set;
        boolean z2 = stickerSet.emojis;
        int i = stickerSet.count;
        TextView textView = this.c;
        if (z2) {
            textView.setText(of6.G(i, "EmojiCount", new Object[0]));
        } else {
            textView.setText(of6.G(i, "Stickers", new Object[0]));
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
        af0 af0Var = this.d;
        if (document != null) {
            TLObject x = pe4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
            if (x == null) {
                x = document;
            }
            bmb d = mr3.d(stickerSetCovered.set.thumbs, wtb.a7, 1.0f, false);
            boolean z3 = x instanceof TLRPC.Document;
            if (z3) {
                k = cr5.c(pe4.x(document.thumbs, 90, false, null, false), document);
            } else {
                k = cr5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
            }
            if (z3 && (s87.K2(document, true) || s87.M4(document))) {
                if (d != null) {
                    af0Var.q(cr5.b(document), "50_50", d, stickerSetCovered);
                    return;
                } else {
                    af0Var.j(cr5.b(document), "50_50", k, null, 0, stickerSetCovered);
                    return;
                }
            } else if (k != null && k.p == 1) {
                af0Var.o(k, "50_50", "tgs", d, stickerSetCovered);
                return;
            } else {
                af0Var.o(k, "50_50", "webp", d, stickerSetCovered);
                return;
            }
        }
        af0Var.o(null, null, "webp", null, stickerSetCovered);
    }

    public final void c(boolean z) {
        int i;
        d19 d19Var;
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
            d19 d19Var2 = this.f;
            d19 d19Var3 = this.e;
            if (z) {
                if (z2) {
                    d19Var = d19Var3;
                } else {
                    d19Var = d19Var2;
                }
                this.n = d19Var;
                d19Var2.setVisibility(0);
                d19Var3.setVisibility(0);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.r = animatorSet2;
                animatorSet2.setDuration(250L);
                AnimatorSet animatorSet3 = this.r;
                Property property = View.ALPHA;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(d19Var3, property, f2);
                Property property2 = View.SCALE_X;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(d19Var3, property2, f2);
                float[] fArr = {f2};
                Property property3 = View.SCALE_Y;
                animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(d19Var3, property3, fArr), ObjectAnimator.ofFloat(d19Var2, property, f), ObjectAnimator.ofFloat(d19Var2, property2, f), ObjectAnimator.ofFloat(d19Var2, property3, f));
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
            d19Var3.setVisibility(i);
            d19Var3.setAlpha(f2);
            d19Var3.setScaleX(f2);
            d19Var3.setScaleY(f2);
            if (!this.x) {
                i2 = 0;
            }
            d19Var2.setVisibility(i2);
            d19Var2.setAlpha(f);
            d19Var2.setScaleX(f);
            d19Var2.setScaleY(f);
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
            canvas.drawLine(0.0f, getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, wtb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(64.0f) + (this.h ? 1 : 0), 1073741824));
    }

    @Override
    public void setChecked(boolean z) {
        a(z, true, true);
    }

    public void setOnCheckedChangeListener(ps psVar) {
        this.w = psVar;
    }

    @Override
    public final void toggle() {
        if (this.a) {
            setChecked(!this.x);
        }
    }
}
