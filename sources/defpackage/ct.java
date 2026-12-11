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
    public final u39 e;
    public final u39 f;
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
            u39 u39Var = new u39(context);
            this.f = u39Var;
            this.n = u39Var;
            u39Var.setText(jh6.M0(2131754479, null));
            hxb.X(u39Var, jwb.Hi, null);
            u39Var.setProgressColor(jwb.x0(null, jwb.Ci, false));
            int i = jwb.Di;
            int x0 = jwb.x0(null, i, false);
            jwb.x0(null, jwb.Fi, false);
            u39Var.setBackground(awb.e(x0, 14.0f));
            Drawable background = u39Var.getBackground();
            dxb M = hxb.M(i);
            u39Var.setBackground(background);
            hxb.j(u39Var, background, M, null, null);
            addView(u39Var, b1f.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            int M2 = am.M(60.0f);
            u39 u39Var2 = new u39(context);
            this.e = u39Var2;
            u39Var2.setAllCaps(false);
            u39Var2.setMinWidth(M2);
            u39Var2.setMinimumWidth(M2);
            u39Var2.setTextSize(1, 14.0f);
            int i2 = jwb.Gi;
            hxb.X(u39Var2, i2, null);
            u39Var2.setText(jh6.M0(2131744431, null));
            pg0 I0 = jwb.I0(am.M(3.0f), jwb.x0(null, i2, false));
            dxb g = hxb.g(i2, 25);
            u39Var2.setBackground(I0);
            hxb.j(u39Var2, I0, null, g, null);
            u39Var2.setTypeface(am.o());
            sbf.a(u39Var2, 8.0f, 0.0f, 8.0f, 0.0f);
            u39Var2.setOutlineProvider(null);
            addView(u39Var2, b1f.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
            k1 k1Var = new k1(this, (byte) 11);
            u39Var.setOnClickListener(k1Var);
            u39Var2.setOnClickListener(k1Var);
            c(false);
        } else {
            this.f = null;
            this.e = null;
        }
        TextView textView = new TextView(context);
        this.b = textView;
        hxb.X(textView, jwb.G6, null);
        zr8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(b1f.y());
        addView(textView, b1f.i(-2.0f, -2.0f, 8388611, 71.0f, 10.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        hxb.X(textView2, jwb.z6, null);
        zr8.w(textView2, 1, 13.0f, 1, 1);
        textView2.setSingleLine(true);
        textView2.setGravity(b1f.y());
        addView(textView2, b1f.i(-2.0f, -2.0f, 8388611, 71.0f, 35.0f, 21.0f, 0.0f));
        lf0 lf0Var = new lf0(context);
        this.d = lf0Var;
        lf0Var.setAspectFit(true);
        lf0Var.setLayerNum(1);
        addView(lf0Var, b1f.i(48.0f, 48.0f, 8388659, 12.0f, 8.0f, 0.0f, 0.0f));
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
                vn6 vn6Var = ftVar.a;
                int i2 = 1;
                if (z) {
                    a(false, false, false);
                    if (vn6Var.h(stickerSetCovered.set.id) < 0) {
                        u39 u39Var = this.f;
                        if (u39Var != null) {
                            u39Var.a(true, true);
                        }
                        vn6Var.k(stickerSetCovered.set.id, stickerSetCovered);
                    } else {
                        return;
                    }
                }
                i = ((e) ftVar).currentAccount;
                rx6 d0 = rx6.d0(i);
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
        vs5 k;
        this.h = z;
        this.s = stickerSetCovered;
        setWillNotDraw(!z);
        this.b.setText(this.s.set.title);
        TLRPC.StickerSet stickerSet = stickerSetCovered.set;
        boolean z2 = stickerSet.emojis;
        int i = stickerSet.count;
        TextView textView = this.c;
        if (z2) {
            textView.setText(jh6.G(i, "EmojiCount", new Object[0]));
        } else {
            textView.setText(jh6.G(i, "Stickers", new Object[0]));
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
            TLObject x = gf4.x(stickerSetCovered.set.thumbs, 90, false, null, false);
            if (x == null) {
                x = document;
            }
            pob d = ur3.d(stickerSetCovered.set.thumbs, jwb.a7, 1.0f, false);
            boolean z3 = x instanceof TLRPC.Document;
            if (z3) {
                k = vs5.c(gf4.x(document.thumbs, 90, false, null, false), document);
            } else {
                k = vs5.k((TLRPC.PhotoSize) x, document, stickerSetCovered.set.thumb_version);
            }
            if (z3 && (ca7.L2(document, true) || ca7.N4(document))) {
                if (d != null) {
                    lf0Var.q(vs5.b(document), "50_50", d, stickerSetCovered);
                    return;
                } else {
                    lf0Var.j(vs5.b(document), "50_50", k, null, 0, stickerSetCovered);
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
        u39 u39Var;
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
            u39 u39Var2 = this.f;
            u39 u39Var3 = this.e;
            if (z) {
                if (z2) {
                    u39Var = u39Var3;
                } else {
                    u39Var = u39Var2;
                }
                this.n = u39Var;
                u39Var2.setVisibility(0);
                u39Var3.setVisibility(0);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.r = animatorSet2;
                animatorSet2.setDuration(250L);
                AnimatorSet animatorSet3 = this.r;
                Property property = View.ALPHA;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(u39Var3, property, f2);
                Property property2 = View.SCALE_X;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(u39Var3, property2, f2);
                float[] fArr = {f2};
                Property property3 = View.SCALE_Y;
                animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(u39Var3, property3, fArr), ObjectAnimator.ofFloat(u39Var2, property, f), ObjectAnimator.ofFloat(u39Var2, property2, f), ObjectAnimator.ofFloat(u39Var2, property3, f));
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
            u39Var3.setVisibility(i);
            u39Var3.setAlpha(f2);
            u39Var3.setScaleX(f2);
            u39Var3.setScaleY(f2);
            if (!this.x) {
                i2 = 0;
            }
            u39Var2.setVisibility(i2);
            u39Var2.setAlpha(f);
            u39Var2.setScaleX(f);
            u39Var2.setScaleY(f);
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
            canvas.drawLine(0.0f, getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, jwb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(64.0f) + (this.h ? 1 : 0), 1073741824));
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
