package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class j6b extends FrameLayout implements tue {
    public final TextView H;
    public final TextView I;
    public final xp8 J;
    public final ImageView K;
    public AnimatorSet L;
    public final byte a;
    public final s47 b;
    public final TextView c;
    public final wf0 d;
    public final xg2 e;
    public boolean f;
    public final ImageView h;
    public final ImageView n;
    public dpd r;
    public boolean s;
    public final Rect w;
    public boolean x;
    public final FrameLayout y;

    public j6b(Context context, int i) {
        super(context);
        int i2;
        float f;
        float f2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        float f3;
        float f4;
        int i8;
        int i9;
        int i10;
        this.w = new Rect();
        this.a = i;
        wf0 wf0Var = new wf0(context);
        this.d = wf0Var;
        wf0Var.setAspectFit(true);
        wf0Var.setLayerNum(1);
        boolean z = rf6.a0;
        if (z) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        int i11 = i2 | 48;
        if (z) {
            f = 0.0f;
        } else {
            f = 13.0f;
        }
        if (z) {
            f2 = 13.0f;
        } else {
            f2 = 0.0f;
        }
        addView(wf0Var, g2i.d(40, 40.0f, i11, f, 9.0f, f2, 0.0f));
        if (i != 0) {
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            if (i != 3) {
                int i12 = ave.Ei;
                rq9 d0 = ave.d0(ave.v0(null, i12, false), 1, -1);
                xve M = bwe.M(i12);
                imageView.setBackground(d0);
                bwe.j(imageView, d0, null, M, null);
            }
            if (i == 1) {
                int i13 = ave.Di;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                bwe.s(imageView, i13, null, mode);
                imageView.setImageResource(2131232056);
                imageView.setContentDescription(rf6.M0(2131754834, null));
                if (rf6.a0) {
                    i10 = 3;
                } else {
                    i10 = 5;
                }
                addView(imageView, g2i.e(40, 40, i10 | 16));
                ImageView imageView2 = new ImageView(context);
                this.n = imageView2;
                imageView2.setAlpha(0.0f);
                imageView2.setVisibility(8);
                imageView2.setScaleType(scaleType);
                imageView2.setImageResource(2131231637);
                bwe.s(imageView2, i13, null, mode);
                addView(imageView2, g2i.h(58.0f, 58.0f, 8388613));
                xg2 xg2Var = new xg2(21, null, context);
                this.e = xg2Var;
                xg2Var.b(-1, ave.X5, ave.e7);
                xg2Var.setDrawUnchecked(false);
                xg2Var.setDrawBackgroundAsArc(3);
                addView(xg2Var, g2i.i(24.0f, 24.0f, 8388611, 34.0f, 30.0f, 0.0f, 0.0f));
            } else if (i == 3) {
                bwe.s(imageView, ave.vi, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(2131231204);
                boolean z2 = rf6.a0;
                if (z2) {
                    i8 = 3;
                } else {
                    i8 = 5;
                }
                int i14 = i8 | 48;
                if (z2) {
                    i9 = 10;
                } else {
                    i9 = 0;
                }
                addView(imageView, g2i.d(40, 40.0f, i14, i9, 9.0f, z2 ? 0 : 10, 0.0f));
            }
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.y = frameLayout;
        TextView textView = new TextView(context);
        this.H = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pm.o());
        textView.setText(rf6.M0(2131754479, null));
        bwe.X(textView, ave.Bi, null);
        int i15 = ave.xi;
        int v0 = ave.v0(null, i15, false);
        int i16 = ave.zi;
        rq9 d = sue.d(v0, ave.v0(null, i16, false), 14.0f);
        xve M2 = bwe.M(i15);
        xve M3 = bwe.M(i16);
        textView.setBackground(d);
        bwe.j(textView, d, M2, M3, null);
        textView.setPadding(pm.M(14.0f), 0, pm.M(14.0f), 0);
        textView.setGravity(17);
        textView.setOnClickListener(new u20(this, (byte) 16));
        if (rf6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        frameLayout.addView(textView, g2i.h(-2.0f, 28.0f, i3 | 16));
        u8i.a(textView);
        TextView textView2 = new TextView(context);
        this.I = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pm.o());
        textView2.setText(rf6.M0(2131744273, null));
        bwe.X(textView2, ave.Ai, null);
        rq9 d2 = sue.d(0, ave.v0(null, i15, false) & 452984831, 14.0f);
        xve g = bwe.g(i15, 26);
        textView2.setBackground(d2);
        bwe.j(textView2, d2, null, g, null);
        textView2.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
        textView2.setGravity(17);
        textView2.setOnClickListener(new u20(this, (byte) 16));
        if (rf6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        frameLayout.addView(textView2, g2i.i(-2.0f, 32.0f, i4 | 16, 0.0f, -2.0f, 0.0f, 0.0f));
        u8i.a(textView2);
        xp8 xp8Var = new xp8(pm.M(4.0f), null, context, false);
        this.J = xp8Var;
        xp8Var.setIcon(2131624327);
        xp8Var.b(rf6.M0(2131743289, null), new u20(this, (byte) 16), false);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) xp8Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = pm.M(1.0f);
            marginLayoutParams.topMargin = pm.M(1.0f);
            int M4 = pm.M(20.0f);
            marginLayoutParams.height = M4;
            marginLayoutParams.width = M4;
            ((ViewGroup.MarginLayoutParams) xp8Var.getTextView().getLayoutParams()).leftMargin = pm.M(3.0f);
            xp8Var.getChildAt(0).setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        } catch (Exception unused) {
        }
        FrameLayout frameLayout2 = this.y;
        xp8 xp8Var2 = this.J;
        if (rf6.a0) {
            i5 = 3;
        } else {
            i5 = 5;
        }
        frameLayout2.addView(xp8Var2, g2i.h(-2.0f, 28.0f, i5 | 16));
        u8i.a(this.J);
        this.y.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
        View view = this.y;
        if (rf6.a0) {
            i6 = 3;
        } else {
            i6 = 5;
        }
        addView(view, g2i.d(-2, -1.0f, i6, 0.0f, 0.0f, 0.0f, 0.0f));
        this.y.setOnClickListener(new nea(this, (byte) 18));
        s47 s47Var = new s47(context, (byte) 9);
        this.b = s47Var;
        ws7.i(s47Var);
        bwe.X(s47Var, ave.A6, null);
        s47Var.setTextSize(1, 16.0f);
        s47Var.setTypeface(pm.o());
        s47Var.setLines(1);
        s47Var.setMaxLines(1);
        s47Var.setSingleLine(true);
        s47Var.setEllipsize(TextUtils.TruncateAt.END);
        s47Var.setGravity(g2i.y());
        addView(s47Var, g2i.i(-2.0f, -2.0f, 8388611, 71.0f, 9.0f, 70.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        bwe.X(textView3, ave.t6, null);
        qp8.x(textView3, 1, 13.0f, 1, 1);
        textView3.setSingleLine(true);
        textView3.setGravity(g2i.y());
        addView(textView3, g2i.i(-2.0f, -2.0f, 8388611, 71.0f, 32.0f, 70.0f, 0.0f));
        if (i == 3) {
            ImageView imageView3 = new ImageView(context);
            this.K = imageView3;
            imageView3.setImageResource(2131232111);
            imageView3.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
            bwe.s(imageView3, ave.s6, null, PorterDuff.Mode.SRC_IN);
            int i17 = ave.c6;
            rq9 d02 = ave.d0(ave.v0(null, i17, false), 1, -1);
            xve M5 = bwe.M(i17);
            imageView3.setBackground(d02);
            bwe.j(imageView3, d02, null, M5, null);
            imageView3.setVisibility(8);
            boolean z3 = rf6.a0;
            if (z3) {
                i7 = 3;
            } else {
                i7 = 5;
            }
            int i18 = i7 | 16;
            if (z3) {
                f3 = 4.0f;
            } else {
                f3 = 0.0f;
            }
            if (z3) {
                f4 = 0.0f;
            } else {
                f4 = 4.0f;
            }
            addView(imageView3, g2i.d(-2, -2.0f, i18, f3, 0.0f, f4, 0.0f));
        }
        e(0);
    }

    public final boolean a() {
        byte b = this.a;
        if (b == 1) {
            return this.e.a.q;
        }
        if (b == 3) {
            if (this.h.getVisibility() != 0) {
                return false;
            }
        } else if (!this.x || this.y.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.g6));
    }

    public final void b(boolean z, boolean z2) {
        float f;
        float f2;
        byte b = this.a;
        if (b == 1) {
            this.e.a(z, z2);
            return;
        }
        int i = 4;
        float f3 = 0.0f;
        float f4 = 0.1f;
        if (b == 3) {
            ImageView imageView = this.h;
            if (z2) {
                imageView.animate().cancel();
                ViewPropertyAnimator listener = imageView.animate().setListener(new h6b(this, z, (byte) 0));
                if (z) {
                    f3 = 1.0f;
                }
                ViewPropertyAnimator alpha = listener.alpha(f3);
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.1f;
                }
                ViewPropertyAnimator scaleX = alpha.scaleX(f2);
                if (z) {
                    f4 = 1.0f;
                }
                scaleX.scaleY(f4).setDuration(150L).start();
                return;
            }
            if (z) {
                i = 0;
            }
            imageView.setVisibility(i);
            if (!z) {
                imageView.setAlpha(0.0f);
                imageView.setScaleX(0.1f);
                imageView.setScaleY(0.1f);
                return;
            }
            imageView.setAlpha(1.0f);
            imageView.setScaleX(1.0f);
            imageView.setScaleY(1.0f);
        } else if (this.x) {
            FrameLayout frameLayout = this.y;
            if (z2) {
                frameLayout.animate().cancel();
                ViewPropertyAnimator listener2 = frameLayout.animate().setListener(new h6b(this, z, (byte) 1));
                if (z) {
                    f3 = 1.0f;
                }
                ViewPropertyAnimator alpha2 = listener2.alpha(f3);
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.1f;
                }
                ViewPropertyAnimator scaleX2 = alpha2.scaleX(f);
                if (z) {
                    f4 = 1.0f;
                }
                scaleX2.scaleY(f4).setDuration(150L).start();
                return;
            }
            if (z) {
                i = 0;
            }
            frameLayout.setVisibility(i);
            if (!z) {
                frameLayout.setAlpha(0.0f);
                frameLayout.setScaleX(0.1f);
                frameLayout.setScaleY(0.1f);
                return;
            }
            frameLayout.setAlpha(1.0f);
            frameLayout.setScaleX(1.0f);
            frameLayout.setScaleY(1.0f);
        }
    }

    public final void c(final boolean z) {
        float f;
        if (this.a == 1) {
            float f2 = 0.0f;
            float f3 = 1.0f;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
                f2 = 1.0f;
            }
            float[] fArr = {f, f2};
            float f4 = 0.66f;
            if (z) {
                f3 = 0.66f;
                f4 = 1.0f;
            }
            float[] fArr2 = {f4, f3};
            ImageView imageView = this.n;
            imageView.setVisibility(0);
            ViewPropertyAnimator duration = imageView.animate().alpha(fArr[0]).scaleX(fArr2[0]).scaleY(fArr2[0]).setDuration(200L);
            t43 t43Var = dv3.a;
            duration.setInterpolator(t43Var).withEndAction(new Runnable(this) {
                public final j6b b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z2 = z;
                    j6b j6bVar = this.b;
                    switch (b) {
                        case 0:
                            if (!z2) {
                                j6bVar.n.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (z2) {
                                j6bVar.y.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (z2) {
                                j6bVar.h.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            if (this.x) {
                FrameLayout frameLayout = this.y;
                frameLayout.setVisibility(0);
                frameLayout.animate().alpha(fArr[1]).scaleX(fArr2[1]).scaleY(fArr2[1]).setDuration(200L).setInterpolator(t43Var).withEndAction(new Runnable(this) {
                    public final j6b b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        boolean z2 = z;
                        j6b j6bVar = this.b;
                        switch (b) {
                            case 0:
                                if (!z2) {
                                    j6bVar.n.setVisibility(8);
                                    return;
                                }
                                return;
                            case 1:
                                if (z2) {
                                    j6bVar.y.setVisibility(8);
                                    return;
                                }
                                return;
                            default:
                                if (z2) {
                                    j6bVar.h.setVisibility(8);
                                    return;
                                }
                                return;
                        }
                    }
                }).start();
                return;
            }
            ImageView imageView2 = this.h;
            imageView2.setVisibility(0);
            imageView2.animate().alpha(fArr[1]).scaleX(fArr2[1]).scaleY(fArr2[1]).setDuration(200L).setInterpolator(t43Var).withEndAction(new Runnable(this) {
                public final j6b b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z2 = z;
                    j6b j6bVar = this.b;
                    switch (b) {
                        case 0:
                            if (!z2) {
                                j6bVar.n.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (z2) {
                                j6bVar.y.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (z2) {
                                j6bVar.h.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
        }
    }

    public final void d(dpd dpdVar, boolean z, boolean z2) {
        int i;
        dpd dpdVar2;
        String str;
        TLRPC.Document document;
        tq5 k;
        int i2;
        String str2;
        this.f = z;
        this.r = dpdVar;
        this.s = z2;
        wf0 wf0Var = this.d;
        wf0Var.setVisibility(0);
        s47 s47Var = this.b;
        s47Var.setTranslationY(0.0f);
        s47Var.setText(this.r.set.title);
        boolean z3 = this.r.set.archived;
        TextView textView = this.c;
        if (z3) {
            s47Var.setAlpha(0.5f);
            textView.setAlpha(0.5f);
            wf0Var.setAlpha(0.5f);
        } else {
            s47Var.setAlpha(1.0f);
            textView.setAlpha(1.0f);
            wf0Var.setAlpha(1.0f);
        }
        boolean z4 = dpdVar.set.emojis;
        this.x = z4;
        int i3 = 8;
        if (z4) {
            i = 0;
        } else {
            i = 8;
        }
        this.y.setVisibility(i);
        if (!this.x) {
            i3 = 0;
        }
        this.h.setVisibility(i3);
        wf0Var.setColorFilter(null);
        ArrayList<TLRPC.Document> arrayList = dpdVar.documents;
        String str3 = "Stickers";
        if (arrayList != null && !arrayList.isEmpty()) {
            if (this.x) {
                str3 = "EmojiCount";
            }
            textView.setText(rf6.G(arrayList.size(), str3, new Object[0]));
            int i4 = 0;
            while (true) {
                if (i4 < arrayList.size()) {
                    document = arrayList.get(i4);
                    if (document != null && document.id == dpdVar.set.thumb_document_id) {
                        break;
                    }
                    i4++;
                } else {
                    document = null;
                    break;
                }
            }
            if (document == null) {
                document = arrayList.get(0);
            }
            TLRPC.Document document2 = document;
            a3i.e(1);
            TLObject y = le4.y(dpdVar.set.thumbs, 90, false, null, false);
            if (y == null) {
                y = document2;
            }
            ijb d = lr3.d(dpdVar.set.thumbs, ave.U6, 1.0f, false);
            boolean z5 = y instanceof TLRPC.Document;
            if (z5) {
                k = tq5.d(le4.y(document2.thumbs, 90, false, null, false), document2);
            } else {
                k = tq5.k((TLRPC.PhotoSize) y, document2, dpdVar.set.thumb_version);
            }
            tq5 tq5Var = k;
            if (this.x) {
                i2 = 16388;
            } else {
                i2 = 1;
            }
            if (!a3i.e(i2)) {
                str2 = "_firstframe";
            } else {
                str2 = "";
            }
            String concat = "50_50".concat(str2);
            if (z5 && (z77.W2(document2, true) || z77.b5(document2))) {
                if (d != null) {
                    wf0Var.q(tq5.c(document2), concat, d, dpdVar);
                    dpdVar2 = dpdVar;
                } else {
                    wf0Var.j(tq5.c(document2), concat, tq5Var, null, 0, dpdVar);
                    dpdVar2 = dpdVar;
                }
                if (z77.P4(document2)) {
                    wf0Var.setColorFilter(ave.p3);
                }
            } else {
                dpdVar2 = dpdVar;
                if (tq5Var != null && tq5Var.p == 1) {
                    wf0Var.o(tq5Var, concat, "tgs", d, dpdVar2);
                } else {
                    wf0Var.o(tq5Var, concat, "webp", d, dpdVar2);
                }
            }
        } else {
            dpdVar2 = dpdVar;
            if (dpdVar2.set.emojis) {
                str3 = "EmojiCount";
            }
            textView.setText(rf6.G(0, str3, new Object[0]));
            wf0Var.setImageDrawable(null);
            if (dpdVar2.set.thumb_document_id != 0) {
                en.g(zhf.w0).b(dpdVar2.set.thumb_document_id, new q77(this, (byte) 2));
            }
        }
        if (this.s) {
            if (dpdVar2.set.emojis) {
                str = "t.me/addemoji/";
            } else {
                str = "t.me/addstickers/";
            }
            textView.setText(str + dpdVar2.set.short_name);
        }
    }

    public final void e(int i) {
        boolean z;
        boolean z2;
        boolean z3;
        float f;
        float f2;
        float f3;
        int i2;
        float f4;
        float f5;
        float f6;
        int i3;
        float f7;
        AnimatorSet animatorSet = this.L;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.L = null;
        }
        int i4 = 0;
        xp8 xp8Var = this.J;
        if (i == 1) {
            xp8Var.b(rf6.M0(2131743289, null), new u20(this, (byte) 16), false);
        } else if (i == 2) {
            xp8Var.b(rf6.M0(2131745610, null), new u20(this, (byte) 16), false);
        }
        if (i != 1 && i != 2) {
            z = false;
        } else {
            z = true;
        }
        xp8Var.setEnabled(z);
        if (i == 3) {
            z2 = true;
        } else {
            z2 = false;
        }
        TextView textView = this.H;
        textView.setEnabled(z2);
        if (i == 4) {
            z3 = true;
        } else {
            z3 = false;
        }
        TextView textView2 = this.I;
        textView2.setEnabled(z3);
        float f8 = 0.0f;
        float f9 = 1.0f;
        if (i != 1 && i != 2) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        xp8Var.setAlpha(f);
        if (i != 1 && i != 2) {
            f2 = 0.6f;
        } else {
            f2 = 1.0f;
        }
        xp8Var.setScaleX(f2);
        if (i != 1 && i != 2) {
            f3 = 0.6f;
        } else {
            f3 = 1.0f;
        }
        xp8Var.setScaleY(f3);
        if (i != 1 && i != 2) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        xp8Var.setVisibility(i2);
        if (i == 3) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        textView.setAlpha(f4);
        if (i == 3) {
            f5 = 1.0f;
        } else {
            f5 = 0.6f;
        }
        textView.setScaleX(f5);
        if (i == 3) {
            f6 = 1.0f;
        } else {
            f6 = 0.6f;
        }
        textView.setScaleY(f6);
        if (i == 3) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        textView.setVisibility(i3);
        if (i == 4) {
            f8 = 1.0f;
        }
        textView2.setAlpha(f8);
        if (i == 4) {
            f7 = 1.0f;
        } else {
            f7 = 0.6f;
        }
        textView2.setScaleX(f7);
        if (i != 4) {
            f9 = 0.6f;
        }
        textView2.setScaleY(f9);
        if (i != 4) {
            i4 = 8;
        }
        textView2.setVisibility(i4);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(pm.M(58.0f), 1073741824);
        FrameLayout frameLayout = this.y;
        frameLayout.measure(-2146483649, makeMeasureSpec);
        int measuredWidth = frameLayout.getMeasuredWidth() + pm.M(26.0f);
        boolean z4 = rf6.a0;
        TextView textView3 = this.c;
        s47 s47Var = this.b;
        if (z4) {
            ((ViewGroup.MarginLayoutParams) s47Var.getLayoutParams()).leftMargin = measuredWidth;
            ((ViewGroup.MarginLayoutParams) textView3.getLayoutParams()).leftMargin = measuredWidth;
            return;
        }
        ((ViewGroup.MarginLayoutParams) s47Var.getLayoutParams()).rightMargin = measuredWidth;
        ((ViewGroup.MarginLayoutParams) textView3.getLayoutParams()).rightMargin = measuredWidth;
    }

    public dpd getStickersSet() {
        return this.r;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.f) {
            if (rf6.a0) {
                M = 0.0f;
            } else {
                M = pm.M(71.0f);
            }
            float f = M;
            float height = getHeight() - 1;
            int width = getWidth() - getPaddingRight();
            if (rf6.a0) {
                i = pm.M(71.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, height, width - i, getHeight() - 1, ave.h0);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        xg2 xg2Var = this.e;
        if (xg2Var != null && xg2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(true);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(58.0f) + (this.f ? 1 : 0), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        FrameLayout frameLayout;
        ImageView imageView;
        Drawable background = getBackground();
        Rect rect = this.w;
        if (background != null && (imageView = this.h) != null) {
            imageView.getHitRect(rect);
            if (rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return true;
            }
        }
        if (getBackground() != null && this.x && (frameLayout = this.y) != null) {
            frameLayout.getHitRect(rect);
            if (rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setChecked(boolean z) {
        b(z, true);
    }

    public void setDeleteAction(View.OnClickListener onClickListener) {
        int i;
        ImageView imageView = this.K;
        if (imageView != null) {
            if (onClickListener == null) {
                i = 8;
            } else {
                i = 0;
            }
            imageView.setVisibility(i);
            imageView.setOnClickListener(onClickListener);
        }
    }

    public void setNeedDivider(boolean z) {
        this.f = z;
    }

    public void setOnOptionsClick(View.OnClickListener onClickListener) {
        ImageView imageView = this.h;
        if (imageView == null) {
            return;
        }
        imageView.setOnClickListener(onClickListener);
    }

    public void setOnReorderButtonTouchListener(View.OnTouchListener onTouchListener) {
        this.n.setOnTouchListener(onTouchListener);
    }

    public void setReorderable(boolean z) {
        c(z);
    }

    @Override
    public final void updateColors() {
    }
}
