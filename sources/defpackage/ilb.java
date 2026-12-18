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
public final class ilb extends FrameLayout implements c6c {
    public final TextView H;
    public final TextView I;
    public final d09 J;
    public final ImageView K;
    public AnimatorSet L;
    public final byte a;
    public final ch9 b;
    public final TextView c;
    public final xf0 d;
    public final ck2 e;
    public boolean f;
    public final ImageView h;
    public final ImageView n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public final Rect w;
    public boolean x;
    public final FrameLayout y;

    public ilb(Context context, int i) {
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
        xf0 xf0Var = new xf0(context);
        this.d = xf0Var;
        xf0Var.setAspectFit(true);
        xf0Var.setLayerNum(1);
        boolean z = on6.a0;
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
        addView(xf0Var, zdf.d(40, 40.0f, i11, f, 9.0f, f2, 0.0f));
        if (i != 0) {
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            if (i != 3) {
                int i12 = j6c.Ei;
                w2a c0 = j6c.c0(j6c.v0(null, i12, false), 1, -1);
                i7c M = m7c.M(i12);
                imageView.setBackground(c0);
                m7c.j(imageView, c0, null, M, null);
            }
            if (i == 1) {
                int i13 = j6c.Di;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                m7c.s(imageView, i13, null, mode);
                imageView.setImageResource(2131232055);
                imageView.setContentDescription(on6.M0(2131754834, null));
                if (on6.a0) {
                    i10 = 3;
                } else {
                    i10 = 5;
                }
                addView(imageView, zdf.e(40, 40, i10 | 16));
                ImageView imageView2 = new ImageView(context);
                this.n = imageView2;
                imageView2.setAlpha(0.0f);
                imageView2.setVisibility(8);
                imageView2.setScaleType(scaleType);
                imageView2.setImageResource(2131231636);
                m7c.s(imageView2, i13, null, mode);
                addView(imageView2, zdf.h(58.0f, 58.0f, 8388613));
                ck2 ck2Var = new ck2(21, null, context);
                this.e = ck2Var;
                ck2Var.b(-1, j6c.X5, j6c.e7);
                ck2Var.setDrawUnchecked(false);
                ck2Var.setDrawBackgroundAsArc(3);
                addView(ck2Var, zdf.i(24.0f, 24.0f, 8388611, 34.0f, 30.0f, 0.0f, 0.0f));
            } else if (i == 3) {
                m7c.s(imageView, j6c.vi, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(2131231203);
                boolean z2 = on6.a0;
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
                addView(imageView, zdf.d(40, 40.0f, i14, i9, 9.0f, z2 ? 0 : 10, 0.0f));
            }
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.y = frameLayout;
        TextView textView = new TextView(context);
        this.H = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cm.o());
        textView.setText(on6.M0(2131754479, null));
        m7c.X(textView, j6c.Bi, null);
        int i15 = j6c.xi;
        int v0 = j6c.v0(null, i15, false);
        int i16 = j6c.zi;
        w2a d = b6c.d(v0, j6c.v0(null, i16, false), 14.0f);
        i7c M2 = m7c.M(i15);
        i7c M3 = m7c.M(i16);
        textView.setBackground(d);
        m7c.j(textView, d, M2, M3, null);
        textView.setPadding(cm.M(14.0f), 0, cm.M(14.0f), 0);
        textView.setGravity(17);
        textView.setOnClickListener(new p20(this, (byte) 16));
        if (on6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        frameLayout.addView(textView, zdf.h(-2.0f, 28.0f, i3 | 16));
        nkf.a(textView);
        TextView textView2 = new TextView(context);
        this.I = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cm.o());
        textView2.setText(on6.M0(2131744379, null));
        m7c.X(textView2, j6c.Ai, null);
        w2a d2 = b6c.d(0, j6c.v0(null, i15, false) & 452984831, 14.0f);
        i7c g = m7c.g(i15, 26);
        textView2.setBackground(d2);
        m7c.j(textView2, d2, null, g, null);
        textView2.setPadding(cm.M(12.0f), 0, cm.M(12.0f), 0);
        textView2.setGravity(17);
        textView2.setOnClickListener(new p20(this, (byte) 16));
        if (on6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        frameLayout.addView(textView2, zdf.i(-2.0f, 32.0f, i4 | 16, 0.0f, -2.0f, 0.0f, 0.0f));
        nkf.a(textView2);
        d09 d09Var = new d09(cm.M(4.0f), null, context, false);
        this.J = d09Var;
        d09Var.setIcon(2131624326);
        d09Var.b(on6.M0(2131743398, null), new p20(this, (byte) 16), false);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) d09Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = cm.M(1.0f);
            marginLayoutParams.topMargin = cm.M(1.0f);
            int M4 = cm.M(20.0f);
            marginLayoutParams.height = M4;
            marginLayoutParams.width = M4;
            ((ViewGroup.MarginLayoutParams) d09Var.getTextView().getLayoutParams()).leftMargin = cm.M(3.0f);
            d09Var.getChildAt(0).setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
        } catch (Exception unused) {
        }
        FrameLayout frameLayout2 = this.y;
        d09 d09Var2 = this.J;
        if (on6.a0) {
            i5 = 3;
        } else {
            i5 = 5;
        }
        frameLayout2.addView(d09Var2, zdf.h(-2.0f, 28.0f, i5 | 16));
        nkf.a(this.J);
        this.y.setPadding(cm.M(10.0f), 0, cm.M(10.0f), 0);
        View view = this.y;
        if (on6.a0) {
            i6 = 3;
        } else {
            i6 = 5;
        }
        addView(view, zdf.d(-2, -1.0f, i6, 0.0f, 0.0f, 0.0f, 0.0f));
        this.y.setOnClickListener(new wya(this, (byte) 15));
        ch9 ch9Var = new ch9(context, (byte) 4);
        this.b = ch9Var;
        v18.i(ch9Var);
        m7c.X(ch9Var, j6c.A6, null);
        ch9Var.setTextSize(1, 16.0f);
        ch9Var.setTypeface(cm.o());
        ch9Var.setLines(1);
        ch9Var.setMaxLines(1);
        ch9Var.setSingleLine(true);
        ch9Var.setEllipsize(TextUtils.TruncateAt.END);
        ch9Var.setGravity(zdf.y());
        addView(ch9Var, zdf.i(-2.0f, -2.0f, 8388611, 71.0f, 9.0f, 70.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        m7c.X(textView3, j6c.t6, null);
        wz8.x(textView3, 1, 13.0f, 1, 1);
        textView3.setSingleLine(true);
        textView3.setGravity(zdf.y());
        addView(textView3, zdf.i(-2.0f, -2.0f, 8388611, 71.0f, 32.0f, 70.0f, 0.0f));
        if (i == 3) {
            ImageView imageView3 = new ImageView(context);
            this.K = imageView3;
            imageView3.setImageResource(2131232110);
            imageView3.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
            m7c.s(imageView3, j6c.s6, null, PorterDuff.Mode.SRC_IN);
            int i17 = j6c.c6;
            w2a c02 = j6c.c0(j6c.v0(null, i17, false), 1, -1);
            i7c M5 = m7c.M(i17);
            imageView3.setBackground(c02);
            m7c.j(imageView3, c02, null, M5, null);
            imageView3.setVisibility(8);
            boolean z3 = on6.a0;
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
            addView(imageView3, zdf.d(-2, -2.0f, i18, f3, 0.0f, f4, 0.0f));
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
        hashSet.add(Integer.valueOf(j6c.g6));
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
                ViewPropertyAnimator listener = imageView.animate().setListener(new glb(this, z, (byte) 0));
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
                ViewPropertyAnimator listener2 = frameLayout.animate().setListener(new glb(this, z, (byte) 1));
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
            i83 i83Var = ry3.a;
            duration.setInterpolator(i83Var).withEndAction(new Runnable(this) {
                public final ilb b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z2 = z;
                    ilb ilbVar = this.b;
                    switch (b) {
                        case 0:
                            if (!z2) {
                                ilbVar.n.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (z2) {
                                ilbVar.y.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (z2) {
                                ilbVar.h.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            if (this.x) {
                FrameLayout frameLayout = this.y;
                frameLayout.setVisibility(0);
                frameLayout.animate().alpha(fArr[1]).scaleX(fArr2[1]).scaleY(fArr2[1]).setDuration(200L).setInterpolator(i83Var).withEndAction(new Runnable(this) {
                    public final ilb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        boolean z2 = z;
                        ilb ilbVar = this.b;
                        switch (b) {
                            case 0:
                                if (!z2) {
                                    ilbVar.n.setVisibility(8);
                                    return;
                                }
                                return;
                            case 1:
                                if (z2) {
                                    ilbVar.y.setVisibility(8);
                                    return;
                                }
                                return;
                            default:
                                if (z2) {
                                    ilbVar.h.setVisibility(8);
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
            imageView2.animate().alpha(fArr[1]).scaleX(fArr2[1]).scaleY(fArr2[1]).setDuration(200L).setInterpolator(i83Var).withEndAction(new Runnable(this) {
                public final ilb b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z2 = z;
                    ilb ilbVar = this.b;
                    switch (b) {
                        case 0:
                            if (!z2) {
                                ilbVar.n.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (z2) {
                                ilbVar.y.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (z2) {
                                ilbVar.h.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
        }
    }

    public final void d(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, boolean z, boolean z2) {
        int i;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2;
        String str;
        TLRPC.Document document;
        qy5 k;
        int i2;
        String str2;
        this.f = z;
        this.r = tL_messages_stickerSet;
        this.s = z2;
        xf0 xf0Var = this.d;
        xf0Var.setVisibility(0);
        ch9 ch9Var = this.b;
        ch9Var.setTranslationY(0.0f);
        ch9Var.setText(this.r.set.title);
        boolean z3 = this.r.set.archived;
        TextView textView = this.c;
        if (z3) {
            ch9Var.setAlpha(0.5f);
            textView.setAlpha(0.5f);
            xf0Var.setAlpha(0.5f);
        } else {
            ch9Var.setAlpha(1.0f);
            textView.setAlpha(1.0f);
            xf0Var.setAlpha(1.0f);
        }
        boolean z4 = tL_messages_stickerSet.set.emojis;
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
        xf0Var.setColorFilter(null);
        ArrayList<TLRPC.Document> arrayList = tL_messages_stickerSet.documents;
        String str3 = "Stickers";
        if (arrayList != null && !arrayList.isEmpty()) {
            if (this.x) {
                str3 = "EmojiCount";
            }
            textView.setText(on6.G(arrayList.size(), str3, new Object[0]));
            int i4 = 0;
            while (true) {
                if (i4 < arrayList.size()) {
                    document = arrayList.get(i4);
                    if (document != null && document.id == tL_messages_stickerSet.set.thumb_document_id) {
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
            fk6.e(1);
            TLObject x = kj4.x(tL_messages_stickerSet.set.thumbs, 90, false, null, false);
            if (x == null) {
                x = document2;
            }
            oyb d = av3.d(tL_messages_stickerSet.set.thumbs, j6c.U6, 1.0f, false);
            boolean z5 = x instanceof TLRPC.Document;
            if (z5) {
                k = qy5.c(kj4.x(document2.thumbs, 90, false, null, false), document2);
            } else {
                k = qy5.k((TLRPC.PhotoSize) x, document2, tL_messages_stickerSet.set.thumb_version);
            }
            qy5 qy5Var = k;
            if (this.x) {
                i2 = 16388;
            } else {
                i2 = 1;
            }
            if (!fk6.e(i2)) {
                str2 = "_firstframe";
            } else {
                str2 = "";
            }
            String concat = "50_50".concat(str2);
            if (z5 && (ug7.P2(document2, true) || ug7.S4(document2))) {
                if (d != null) {
                    xf0Var.q(qy5.b(document2), concat, d, tL_messages_stickerSet);
                    tL_messages_stickerSet2 = tL_messages_stickerSet;
                } else {
                    xf0Var.j(qy5.b(document2), concat, qy5Var, null, 0, tL_messages_stickerSet);
                    tL_messages_stickerSet2 = tL_messages_stickerSet;
                }
                if (ug7.G4(document2)) {
                    xf0Var.setColorFilter(j6c.p3);
                }
            } else {
                tL_messages_stickerSet2 = tL_messages_stickerSet;
                if (qy5Var != null && qy5Var.p == 1) {
                    xf0Var.o(qy5Var, concat, "tgs", d, tL_messages_stickerSet2);
                } else {
                    xf0Var.o(qy5Var, concat, "webp", d, tL_messages_stickerSet2);
                }
            }
        } else {
            tL_messages_stickerSet2 = tL_messages_stickerSet;
            if (tL_messages_stickerSet2.set.emojis) {
                str3 = "EmojiCount";
            }
            textView.setText(on6.G(0, str3, new Object[0]));
            xf0Var.setImageDrawable(null);
            if (tL_messages_stickerSet2.set.thumb_document_id != 0) {
                rm.g(ztc.w0).b(tL_messages_stickerSet2.set.thumb_document_id, new jg7(this, (byte) 2));
            }
        }
        if (this.s) {
            if (tL_messages_stickerSet2.set.emojis) {
                str = "t.me/addemoji/";
            } else {
                str = "t.me/addstickers/";
            }
            textView.setText(str + tL_messages_stickerSet2.set.short_name);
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
        d09 d09Var = this.J;
        if (i == 1) {
            d09Var.b(on6.M0(2131743398, null), new p20(this, (byte) 16), false);
        } else if (i == 2) {
            d09Var.b(on6.M0(2131745685, null), new p20(this, (byte) 16), false);
        }
        if (i != 1 && i != 2) {
            z = false;
        } else {
            z = true;
        }
        d09Var.setEnabled(z);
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
        d09Var.setAlpha(f);
        if (i != 1 && i != 2) {
            f2 = 0.6f;
        } else {
            f2 = 1.0f;
        }
        d09Var.setScaleX(f2);
        if (i != 1 && i != 2) {
            f3 = 0.6f;
        } else {
            f3 = 1.0f;
        }
        d09Var.setScaleY(f3);
        if (i != 1 && i != 2) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        d09Var.setVisibility(i2);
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
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(cm.M(58.0f), 1073741824);
        FrameLayout frameLayout = this.y;
        frameLayout.measure(-2146483649, makeMeasureSpec);
        int measuredWidth = frameLayout.getMeasuredWidth() + cm.M(26.0f);
        boolean z4 = on6.a0;
        TextView textView3 = this.c;
        ch9 ch9Var = this.b;
        if (z4) {
            ((ViewGroup.MarginLayoutParams) ch9Var.getLayoutParams()).leftMargin = measuredWidth;
            ((ViewGroup.MarginLayoutParams) textView3.getLayoutParams()).leftMargin = measuredWidth;
            return;
        }
        ((ViewGroup.MarginLayoutParams) ch9Var.getLayoutParams()).rightMargin = measuredWidth;
        ((ViewGroup.MarginLayoutParams) textView3.getLayoutParams()).rightMargin = measuredWidth;
    }

    public TLRPC.TL_messages_stickerSet getStickersSet() {
        return this.r;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.f) {
            if (on6.a0) {
                M = 0.0f;
            } else {
                M = cm.M(71.0f);
            }
            float f = M;
            float height = getHeight() - 1;
            int width = getWidth() - getPaddingRight();
            if (on6.a0) {
                i = cm.M(71.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, height, width - i, getHeight() - 1, j6c.h0);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ck2 ck2Var = this.e;
        if (ck2Var != null && ck2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(true);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(58.0f) + (this.f ? 1 : 0), 1073741824));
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
