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
public final class gnb extends FrameLayout implements e8c {
    public final TextView H;
    public final TextView I;
    public final q19 J;
    public final ImageView K;
    public AnimatorSet L;
    public final byte a;
    public final wi9 b;
    public final TextView c;
    public final yg0 d;
    public final fl2 e;
    public boolean f;
    public final ImageView h;
    public final ImageView n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public final Rect w;
    public boolean x;
    public final FrameLayout y;

    public gnb(Context context, int i) {
        super(context);
        int i2;
        float f;
        float f2;
        int i3;
        int i4;
        float f3;
        int i5;
        int i6;
        int i7;
        float f4;
        float f5;
        int i8;
        int i9;
        int i10;
        this.w = new Rect();
        this.a = i;
        yg0 yg0Var = new yg0(context);
        this.d = yg0Var;
        yg0Var.setAspectFit(true);
        yg0Var.setLayerNum(1);
        boolean z = xo6.a0;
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
        addView(yg0Var, mgf.d(40, 40.0f, i11, f, 9.0f, f2, 0.0f));
        if (i != 0) {
            ImageView imageView = new ImageView(context);
            this.h = imageView;
            imageView.setFocusable(false);
            ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
            imageView.setScaleType(scaleType);
            if (i != 3) {
                int i12 = l8c.Ei;
                l4a d0 = l8c.d0(l8c.v0(null, i12, false), 1, -1);
                j9c M = n9c.M(i12);
                imageView.setBackground(d0);
                n9c.j(imageView, d0, null, M, null);
            }
            if (i == 1) {
                int i13 = l8c.Di;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                n9c.s(imageView, i13, null, mode);
                imageView.setImageResource(2131232056);
                imageView.setContentDescription(xo6.M0(2131754834, null));
                if (xo6.a0) {
                    i10 = 3;
                } else {
                    i10 = 5;
                }
                addView(imageView, mgf.e(40, 40, i10 | 16));
                ImageView imageView2 = new ImageView(context);
                this.n = imageView2;
                imageView2.setAlpha(0.0f);
                imageView2.setVisibility(8);
                imageView2.setScaleType(scaleType);
                imageView2.setImageResource(2131231637);
                n9c.s(imageView2, i13, null, mode);
                addView(imageView2, mgf.h(58.0f, 58.0f, 8388613));
                fl2 fl2Var = new fl2(21, null, context);
                this.e = fl2Var;
                fl2Var.b(-1, l8c.X5, l8c.e7);
                fl2Var.setDrawUnchecked(false);
                fl2Var.setDrawBackgroundAsArc(3);
                addView(fl2Var, mgf.i(24.0f, 24.0f, 8388611, 34.0f, 30.0f, 0.0f, 0.0f));
            } else if (i == 3) {
                n9c.s(imageView, l8c.vi, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(2131231204);
                boolean z2 = xo6.a0;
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
                addView(imageView, mgf.d(40, 40.0f, i14, i9, 9.0f, z2 ? 0 : 10, 0.0f));
            }
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.y = frameLayout;
        TextView textView = new TextView(context);
        this.H = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cn.o());
        textView.setText(xo6.M0(2131754479, null));
        n9c.X(textView, l8c.Bi, null);
        int i15 = l8c.xi;
        int v0 = l8c.v0(null, i15, false);
        int i16 = l8c.zi;
        l4a d = d8c.d(v0, l8c.v0(null, i16, false), 14.0f);
        j9c M2 = n9c.M(i15);
        j9c M3 = n9c.M(i16);
        textView.setBackground(d);
        n9c.j(textView, d, M2, M3, null);
        textView.setPadding(cn.M(14.0f), 0, cn.M(14.0f), 0);
        textView.setGravity(17);
        textView.setOnClickListener(new q30(this, (byte) 16));
        if (xo6.a0) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        frameLayout.addView(textView, mgf.h(-2.0f, 28.0f, i3 | 16));
        anf.a(textView);
        TextView textView2 = new TextView(context);
        this.I = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cn.o());
        textView2.setText(xo6.M0(2131744305, null));
        n9c.X(textView2, l8c.Ai, null);
        l4a d2 = d8c.d(0, l8c.v0(null, i15, false) & 452984831, 14.0f);
        j9c g = n9c.g(i15, 26);
        textView2.setBackground(d2);
        n9c.j(textView2, d2, null, g, null);
        textView2.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        textView2.setGravity(17);
        textView2.setOnClickListener(new q30(this, (byte) 16));
        if (xo6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        frameLayout.addView(textView2, mgf.i(-2.0f, 32.0f, i4 | 16, 0.0f, -2.0f, 0.0f, 0.0f));
        anf.a(textView2);
        q19 q19Var = new q19(cn.M(4.0f), null, context, false);
        this.J = q19Var;
        q19Var.setIcon(2131624327);
        q19Var.b(xo6.M0(2131743322, null), new q30(this, (byte) 16), false);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) q19Var.getIconView().getLayoutParams();
            f3 = 8.0f;
            try {
                marginLayoutParams.leftMargin = cn.M(1.0f);
                marginLayoutParams.topMargin = cn.M(1.0f);
                int M4 = cn.M(20.0f);
                marginLayoutParams.height = M4;
                marginLayoutParams.width = M4;
                ((ViewGroup.MarginLayoutParams) q19Var.getTextView().getLayoutParams()).leftMargin = cn.M(3.0f);
                q19Var.getChildAt(0).setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            f3 = 8.0f;
        }
        FrameLayout frameLayout2 = this.y;
        q19 q19Var2 = this.J;
        if (xo6.a0) {
            i5 = 3;
        } else {
            i5 = 5;
        }
        frameLayout2.addView(q19Var2, mgf.h(-2.0f, 28.0f, i5 | 16));
        anf.a(this.J);
        this.y.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
        View view = this.y;
        if (xo6.a0) {
            i6 = 3;
        } else {
            i6 = 5;
        }
        addView(view, mgf.d(-2, -1.0f, i6, 0.0f, 0.0f, 0.0f, 0.0f));
        this.y.setOnClickListener(new rxa(this, (byte) 17));
        wi9 wi9Var = new wi9(context, (byte) 4);
        this.b = wi9Var;
        j38.i(wi9Var);
        n9c.X(wi9Var, l8c.A6, null);
        wi9Var.setTextSize(1, 16.0f);
        wi9Var.setTypeface(cn.o());
        wi9Var.setLines(1);
        wi9Var.setMaxLines(1);
        wi9Var.setSingleLine(true);
        wi9Var.setEllipsize(TextUtils.TruncateAt.END);
        wi9Var.setGravity(mgf.y());
        addView(wi9Var, mgf.i(-2.0f, -2.0f, 8388611, 71.0f, 9.0f, 70.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        n9c.X(textView3, l8c.t6, null);
        j19.x(textView3, 1, 13.0f, 1, 1);
        textView3.setSingleLine(true);
        textView3.setGravity(mgf.y());
        addView(textView3, mgf.i(-2.0f, -2.0f, 8388611, 71.0f, 32.0f, 70.0f, 0.0f));
        if (i == 3) {
            ImageView imageView3 = new ImageView(context);
            this.K = imageView3;
            imageView3.setImageResource(2131232111);
            imageView3.setPadding(cn.M(f3), cn.M(f3), cn.M(f3), cn.M(f3));
            n9c.s(imageView3, l8c.s6, null, PorterDuff.Mode.SRC_IN);
            int i17 = l8c.c6;
            l4a d02 = l8c.d0(l8c.v0(null, i17, false), 1, -1);
            j9c M5 = n9c.M(i17);
            imageView3.setBackground(d02);
            n9c.j(imageView3, d02, null, M5, null);
            imageView3.setVisibility(8);
            boolean z3 = xo6.a0;
            if (z3) {
                i7 = 3;
            } else {
                i7 = 5;
            }
            int i18 = i7 | 16;
            if (z3) {
                f4 = 4.0f;
            } else {
                f4 = 0.0f;
            }
            if (z3) {
                f5 = 0.0f;
            } else {
                f5 = 4.0f;
            }
            addView(imageView3, mgf.d(-2, -2.0f, i18, f4, 0.0f, f5, 0.0f));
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
        hashSet.add(Integer.valueOf(l8c.g6));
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
                ViewPropertyAnimator listener = imageView.animate().setListener(new enb(this, z, (byte) 0));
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
                ViewPropertyAnimator listener2 = frameLayout.animate().setListener(new enb(this, z, (byte) 1));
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
            m93 m93Var = zz3.a;
            duration.setInterpolator(m93Var).withEndAction(new Runnable(this) {
                public final gnb b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z2 = z;
                    gnb gnbVar = this.b;
                    switch (b) {
                        case 0:
                            if (!z2) {
                                gnbVar.n.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (z2) {
                                gnbVar.y.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (z2) {
                                gnbVar.h.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            if (this.x) {
                FrameLayout frameLayout = this.y;
                frameLayout.setVisibility(0);
                frameLayout.animate().alpha(fArr[1]).scaleX(fArr2[1]).scaleY(fArr2[1]).setDuration(200L).setInterpolator(m93Var).withEndAction(new Runnable(this) {
                    public final gnb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r3;
                        boolean z2 = z;
                        gnb gnbVar = this.b;
                        switch (b) {
                            case 0:
                                if (!z2) {
                                    gnbVar.n.setVisibility(8);
                                    return;
                                }
                                return;
                            case 1:
                                if (z2) {
                                    gnbVar.y.setVisibility(8);
                                    return;
                                }
                                return;
                            default:
                                if (z2) {
                                    gnbVar.h.setVisibility(8);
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
            imageView2.animate().alpha(fArr[1]).scaleX(fArr2[1]).scaleY(fArr2[1]).setDuration(200L).setInterpolator(m93Var).withEndAction(new Runnable(this) {
                public final gnb b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z2 = z;
                    gnb gnbVar = this.b;
                    switch (b) {
                        case 0:
                            if (!z2) {
                                gnbVar.n.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (z2) {
                                gnbVar.y.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (z2) {
                                gnbVar.h.setVisibility(8);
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
        xz5 k;
        int i2;
        String str2;
        this.f = z;
        this.r = tL_messages_stickerSet;
        this.s = z2;
        yg0 yg0Var = this.d;
        yg0Var.setVisibility(0);
        wi9 wi9Var = this.b;
        wi9Var.setTranslationY(0.0f);
        wi9Var.setText(this.r.set.title);
        boolean z3 = this.r.set.archived;
        TextView textView = this.c;
        if (z3) {
            wi9Var.setAlpha(0.5f);
            textView.setAlpha(0.5f);
            yg0Var.setAlpha(0.5f);
        } else {
            wi9Var.setAlpha(1.0f);
            textView.setAlpha(1.0f);
            yg0Var.setAlpha(1.0f);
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
        yg0Var.setColorFilter(null);
        ArrayList<TLRPC.Document> arrayList = tL_messages_stickerSet.documents;
        String str3 = "Stickers";
        if (arrayList != null && !arrayList.isEmpty()) {
            if (this.x) {
                str3 = "EmojiCount";
            }
            textView.setText(xo6.G(arrayList.size(), str3, new Object[0]));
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
            ol6.e(1);
            TLObject y = ok4.y(tL_messages_stickerSet.set.thumbs, 90, false, null, false);
            if (y == null) {
                y = document2;
            }
            q0c d = hw3.d(tL_messages_stickerSet.set.thumbs, l8c.U6, 1.0f, false);
            boolean z5 = y instanceof TLRPC.Document;
            if (z5) {
                k = xz5.c(ok4.y(document2.thumbs, 90, false, null, false), document2);
            } else {
                k = xz5.k((TLRPC.PhotoSize) y, document2, tL_messages_stickerSet.set.thumb_version);
            }
            xz5 xz5Var = k;
            if (this.x) {
                i2 = 16388;
            } else {
                i2 = 1;
            }
            if (!ol6.e(i2)) {
                str2 = "_firstframe";
            } else {
                str2 = "";
            }
            String concat = "50_50".concat(str2);
            if (z5 && (fi7.U2(document2, true) || fi7.Z4(document2))) {
                if (d != null) {
                    yg0Var.q(xz5.b(document2), concat, d, tL_messages_stickerSet);
                    tL_messages_stickerSet2 = tL_messages_stickerSet;
                } else {
                    yg0Var.j(xz5.b(document2), concat, xz5Var, null, 0, tL_messages_stickerSet);
                    tL_messages_stickerSet2 = tL_messages_stickerSet;
                }
                if (fi7.N4(document2)) {
                    yg0Var.setColorFilter(l8c.p3);
                }
            } else {
                tL_messages_stickerSet2 = tL_messages_stickerSet;
                if (xz5Var != null && xz5Var.p == 1) {
                    yg0Var.o(xz5Var, concat, "tgs", d, tL_messages_stickerSet2);
                } else {
                    yg0Var.o(xz5Var, concat, "webp", d, tL_messages_stickerSet2);
                }
            }
        } else {
            tL_messages_stickerSet2 = tL_messages_stickerSet;
            if (tL_messages_stickerSet2.set.emojis) {
                str3 = "EmojiCount";
            }
            textView.setText(xo6.G(0, str3, new Object[0]));
            yg0Var.setImageDrawable(null);
            if (tL_messages_stickerSet2.set.thumb_document_id != 0) {
                rn.g(hwc.w0).b(tL_messages_stickerSet2.set.thumb_document_id, new vh7(this, (byte) 2));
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
        q19 q19Var = this.J;
        if (i == 1) {
            q19Var.b(xo6.M0(2131743322, null), new q30(this, (byte) 16), false);
        } else if (i == 2) {
            q19Var.b(xo6.M0(2131745640, null), new q30(this, (byte) 16), false);
        }
        if (i != 1 && i != 2) {
            z = false;
        } else {
            z = true;
        }
        q19Var.setEnabled(z);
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
        q19Var.setAlpha(f);
        if (i != 1 && i != 2) {
            f2 = 0.6f;
        } else {
            f2 = 1.0f;
        }
        q19Var.setScaleX(f2);
        if (i != 1 && i != 2) {
            f3 = 0.6f;
        } else {
            f3 = 1.0f;
        }
        q19Var.setScaleY(f3);
        if (i != 1 && i != 2) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        q19Var.setVisibility(i2);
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
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(cn.M(58.0f), 1073741824);
        FrameLayout frameLayout = this.y;
        frameLayout.measure(-2146483649, makeMeasureSpec);
        int measuredWidth = frameLayout.getMeasuredWidth() + cn.M(26.0f);
        boolean z4 = xo6.a0;
        TextView textView3 = this.c;
        wi9 wi9Var = this.b;
        if (z4) {
            ((ViewGroup.MarginLayoutParams) wi9Var.getLayoutParams()).leftMargin = measuredWidth;
            ((ViewGroup.MarginLayoutParams) textView3.getLayoutParams()).leftMargin = measuredWidth;
            return;
        }
        ((ViewGroup.MarginLayoutParams) wi9Var.getLayoutParams()).rightMargin = measuredWidth;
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
            if (xo6.a0) {
                M = 0.0f;
            } else {
                M = cn.M(71.0f);
            }
            float f = M;
            float height = getHeight() - 1;
            int width = getWidth() - getPaddingRight();
            if (xo6.a0) {
                i = cn.M(71.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, height, width - i, getHeight() - 1, l8c.h0);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        fl2 fl2Var = this.e;
        if (fl2Var != null && fl2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(true);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(58.0f) + (this.f ? 1 : 0), 1073741824));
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
