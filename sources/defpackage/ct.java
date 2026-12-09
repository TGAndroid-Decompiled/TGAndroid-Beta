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
public final class ct extends FrameLayout implements Checkable {
    public final boolean a;
    public final TextView b;
    public final TextView c;
    public final lf0 d;
    public final f49 e;
    public final f49 f;
    public boolean h;
    public Button n;
    public AnimatorSet r;
    public TLRPC.StickerSetCovered s;
    public bt w;
    public boolean x;

    public ct(Context context, boolean z) {
        super(context);
        this.a = z;
        if (z) {
            f49 f49Var = new f49(context);
            this.f = f49Var;
            this.n = f49Var;
            f49Var.setText(kh6.M0(2131754479, null));
            lxb.X(f49Var, nwb.Hi, null);
            f49Var.setProgressColor(nwb.x0(null, nwb.Ci, false));
            int i = nwb.Di;
            int x0 = nwb.x0(null, i, false);
            nwb.x0(null, nwb.Fi, false);
            f49Var.setBackground(ewb.e(x0, 14.0f));
            Drawable background = f49Var.getBackground();
            hxb M = lxb.M(i);
            f49Var.setBackground(background);
            lxb.j(f49Var, background, M, null, null);
            addView(f49Var, k1f.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            int M2 = bm.M(60.0f);
            f49 f49Var2 = new f49(context);
            this.e = f49Var2;
            f49Var2.setAllCaps(false);
            f49Var2.setMinWidth(M2);
            f49Var2.setMinimumWidth(M2);
            f49Var2.setTextSize(1, 14.0f);
            int i2 = nwb.Gi;
            lxb.X(f49Var2, i2, null);
            f49Var2.setText(kh6.M0(2131744445, null));
            pg0 I0 = nwb.I0(bm.M(3.0f), nwb.x0(null, i2, false));
            hxb g = lxb.g(i2, 25);
            f49Var2.setBackground(I0);
            lxb.j(f49Var2, I0, null, g, null);
            f49Var2.setTypeface(bm.o());
            acf.a(f49Var2, 8.0f, 0.0f, 8.0f, 0.0f);
            f49Var2.setOutlineProvider(null);
            addView(f49Var2, k1f.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            k1 k1Var = new k1(this, (byte) 11);
            f49Var.setOnClickListener(k1Var);
            f49Var2.setOnClickListener(k1Var);
            c(false);
        } else {
            this.f = null;
            this.e = null;
        }
        TextView textView = new TextView(context);
        this.b = textView;
        lxb.X(textView, nwb.G6, null);
        js8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(k1f.y());
        addView(textView, k1f.i(-2.0f, -2.0f, 8388611, 71.0f, 10.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        lxb.X(textView2, nwb.z6, null);
        js8.w(textView2, 1, 13.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setGravity(k1f.y());
        addView(textView2, k1f.i(-2.0f, -2.0f, 8388611, 71.0f, 35.0f, 21.0f, 0.0f));
        lf0 lf0Var = new lf0(context);
        this.d = lf0Var;
        lf0Var.setAspectFit(true);
        lf0Var.setLayerNum(1);
        addView(lf0Var, k1f.i(48.0f, 48.0f, 8388659, 12.0f, 8.0f, 0.0f, 0.0f));
    }

    public final void a(boolean z, boolean z2, boolean z3) {
        bt btVar;
        int i;
        if (this.a && this.x != z) {
            this.x = z;
            c(z2);
            if (z3 && (btVar = this.w) != null) {
                o oVar = (o) btVar;
                ft ftVar = ((et) oVar.b).d;
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) oVar.c;
                wn6 wn6Var = ftVar.a;
                int i2 = 1;
                if (z) {
                    a(false, false, false);
                    if (wn6Var.h(stickerSetCovered.set.id) < 0) {
                        f49 f49Var = this.f;
                        if (f49Var != null) {
                            f49Var.a(true, true);
                        }
                        wn6Var.k(stickerSetCovered.set.id, stickerSetCovered);
                    } else {
                        return;
                    }
                }
                i = ((e) ftVar).currentAccount;
                dy6 d0 = dy6.d0(i);
                Activity parentActivity = ftVar.getParentActivity();
                if (z) {
                    i2 = 2;
                }
                d0.i2(parentActivity, stickerSetCovered, i2, ftVar, false, false);
            }
        }
    }

    public final void b(TLRPC.StickerSetCovered stickerSetCovered, boolean z) {
        TLRPC.Document document;
        ws5 k;
        this.h = z;
        this.s = stickerSetCovered;
        setWillNotDraw(!z);
        this.b.setText(this.s.set.title);
        TLRPC.StickerSet stickerSet = stickerSetCovered.set;
        boolean z2 = stickerSet.emojis;
        int i = stickerSet.count;
        TextView textView = this.c;
        if (z2) {
            textView.setText(kh6.G(i, "EmojiCount", new Object[0]));
        } else {
            textView.setText(kh6.G(i, "Stickers", new Object[0]));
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
        lf0 lf0Var = this.d;
        if (document != null) {
            TLObject x = hf4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
            if (x == null) {
                x = document;
            }
            tob d = vr3.d(stickerSetCovered.set.thumbs, nwb.a7, 1.0f, false);
            boolean z3 = x instanceof TLRPC.Document;
            if (z3) {
                k = ws5.c(hf4.x(document.thumbs, 90, false, null, false), document);
            } else {
                k = ws5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
            }
            if (z3 && (pa7.L2(document, true) || pa7.N4(document))) {
                if (d != null) {
                    lf0Var.q(ws5.b(document), "50_50", d, stickerSetCovered);
                    return;
                } else {
                    lf0Var.j(ws5.b(document), "50_50", k, null, 0, stickerSetCovered);
                    return;
                }
            } else if (k != null && k.p == 1) {
                lf0Var.o(k, "50_50", "tgs", d, stickerSetCovered);
                return;
            } else {
                lf0Var.o(k, "50_50", "webp", d, stickerSetCovered);
                return;
            }
        }
        lf0Var.o(null, null, "webp", null, stickerSetCovered);
    }

    public final void c(boolean z) {
        int i;
        f49 f49Var;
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
            f49 f49Var2 = this.f;
            f49 f49Var3 = this.e;
            if (z) {
                if (z2) {
                    f49Var = f49Var3;
                } else {
                    f49Var = f49Var2;
                }
                this.n = f49Var;
                f49Var2.setVisibility(0);
                f49Var3.setVisibility(0);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.r = animatorSet2;
                animatorSet2.setDuration(250L);
                AnimatorSet animatorSet3 = this.r;
                Property property = View.ALPHA;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(f49Var3, property, f2);
                Property property2 = View.SCALE_X;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(f49Var3, property2, f2);
                float[] fArr = {f2};
                Property property3 = View.SCALE_Y;
                animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(f49Var3, property3, fArr), ObjectAnimator.ofFloat(f49Var2, property, f), ObjectAnimator.ofFloat(f49Var2, property2, f), ObjectAnimator.ofFloat(f49Var2, property3, f));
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
            f49Var3.setVisibility(i);
            f49Var3.setAlpha(f2);
            f49Var3.setScaleX(f2);
            f49Var3.setScaleY(f2);
            if (!this.x) {
                i2 = 0;
            }
            f49Var2.setVisibility(i2);
            f49Var2.setAlpha(f);
            f49Var2.setScaleX(f);
            f49Var2.setScaleY(f);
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
            canvas.drawLine(0.0f, getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, nwb.j0);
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

    public void setOnCheckedChangeListener(bt btVar) {
        this.w = btVar;
    }

    @Override
    public final void toggle() {
        if (this.a) {
            setChecked(!this.x);
        }
    }
}
