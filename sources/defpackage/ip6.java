package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class ip6 extends FrameLayout implements bwb {
    public TLRPC.FileLocation E;
    public boolean F;
    public boolean G;
    public boolean H;
    public int I;
    public int J;
    public final byte K;
    public int L;
    public hp6 M;
    public final int N;
    public final zeb O;
    public boolean P;
    public final gp6 a;
    public final kua b;
    public final kua c;
    public final ewb d;
    public final zc0 e;
    public final ImageView f;
    public ImageView h;
    public TLObject n;
    public TL_stories.StoryItem r;
    public CharSequence s;
    public CharSequence w;
    public String x;
    public int y;

    public ip6(Context context, int i, int i2, boolean z, ewb ewbVar) {
        super(context);
        int i3;
        float f;
        int i4;
        int i5;
        float f2;
        int i6;
        int i7;
        float f3;
        this.L = -1;
        this.N = djc.t0;
        this.O = new zeb(null, false);
        this.d = ewbVar;
        this.I = jwb.w0(jwb.y6, ewbVar);
        this.J = jwb.w0(jwb.n6, ewbVar);
        this.K = i2;
        this.e = new zc0((ewb) null);
        gp6 gp6Var = new gp6(this, context, ewbVar);
        this.a = gp6Var;
        gp6Var.setRoundRadius(am.M(23.0f));
        boolean z2 = jh6.a0;
        if (z2) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        int i8 = i3 | 48;
        if (z2) {
            f = 0.0f;
        } else {
            f = i + 7;
        }
        addView(gp6Var, b1f.d(46, 46.0f, i8, f, 8.0f, z2 ? i + 7 : 0.0f, 0.0f));
        kua kuaVar = new kua(context);
        this.b = kuaVar;
        hxb.W(kuaVar, jwb.G6, ewbVar);
        kuaVar.setTextSize(17);
        kuaVar.setTypeface(am.o());
        if (jh6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        kuaVar.setGravity(i4 | 48);
        boolean z3 = jh6.a0;
        if (z3) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        int i9 = i5 | 48;
        if (z3) {
            f2 = 46.0f;
        } else {
            f2 = i2 + 68;
        }
        addView(kuaVar, b1f.d(-1, 20.0f, i9, f2, 11.5f, z3 ? i2 + 68 : 46.0f, 0.0f));
        ru7.i(kuaVar);
        kua kuaVar2 = new kua(context);
        this.c = kuaVar2;
        kuaVar2.setTextSize(14);
        if (jh6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        kuaVar2.setGravity(i6 | 48);
        boolean z4 = jh6.a0;
        if (z4) {
            i7 = 5;
        } else {
            i7 = 3;
        }
        int i10 = i7 | 48;
        if (z4) {
            f3 = 28.0f;
        } else {
            f3 = i2 + 68;
        }
        addView(kuaVar2, b1f.d(-1, 20.0f, i10, f3, 34.5f, z4 ? i2 + 68 : 28.0f, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.f = imageView;
            imageView.setFocusable(false);
            int i11 = jwb.Ki;
            pg0 f0 = jwb.f0(jwb.w0(i11, ewbVar), 1, -1);
            dxb M = hxb.M(i11);
            imageView.setBackground(f0);
            hxb.j(imageView, f0, null, M, ewbVar);
            imageView.setImageResource(2131231250);
            hxb.s(imageView, jwb.Ji, ewbVar, PorterDuff.Mode.MULTIPLY);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            addView(imageView, b1f.e(60, 64, (jh6.a0 ? 3 : 5) | 48));
            imageView.setOnClickListener(new tf5(this, (byte) 27));
            imageView.setContentDescription(jh6.M0(2131754735, null));
        }
    }

    public final void a() {
        this.a.getImageReceiver().c();
    }

    public final void b() {
        if (!this.P) {
            int i = jwb.y6;
            ewb ewbVar = this.d;
            int w0 = jwb.w0(i, ewbVar);
            int w02 = jwb.w0(jwb.n6, ewbVar);
            if (w0 == this.I && w02 == this.J) {
                return;
            }
            kua kuaVar = this.c;
            if (kuaVar != null) {
                int textColor = kuaVar.getTextColor();
                if (textColor == this.I) {
                    kuaVar.setTextColor(w0);
                } else if (textColor == this.J) {
                    kuaVar.setTextColor(w02);
                }
            }
            this.I = w0;
            this.J = w02;
        }
    }

    public final void c(TLObject tLObject, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        boolean z2;
        int i;
        int i2;
        float f;
        int i3;
        int i4;
        float f2;
        int i5;
        int i6;
        int i7;
        float f3;
        int i8;
        int i9;
        float f4;
        kua kuaVar = this.c;
        kua kuaVar2 = this.b;
        if (tLObject == null) {
            this.w = null;
            this.s = null;
            this.n = null;
            kuaVar2.l("", false);
            kuaVar.l("", false);
            this.a.setImageDrawable(null);
            return;
        }
        this.w = charSequence2;
        this.s = charSequence;
        this.n = tLObject;
        ImageView imageView = this.f;
        int i10 = 3;
        byte b = this.K;
        int i11 = 28;
        if (imageView != null) {
            boolean c = this.M.c(this, false);
            if (c) {
                i5 = 0;
            } else {
                i5 = 4;
            }
            imageView.setVisibility(i5);
            boolean z3 = jh6.a0;
            if (z3) {
                i6 = 5;
            } else {
                i6 = 3;
            }
            int i12 = i6 | 48;
            if (z3) {
                if (c) {
                    i7 = 46;
                } else {
                    i7 = 28;
                }
            } else {
                i7 = b + 68;
            }
            float f5 = i7;
            if (charSequence2 != null && charSequence2.length() <= 0) {
                f3 = 20.5f;
            } else {
                f3 = 11.5f;
            }
            if (jh6.a0) {
                i8 = b + 68;
            } else if (c) {
                i8 = 46;
            } else {
                i8 = 28;
            }
            kuaVar2.setLayoutParams(b1f.d(-1, 20.0f, i12, f5, f3, i8, 0.0f));
            boolean z4 = jh6.a0;
            if (z4) {
                i10 = 5;
            }
            int i13 = i10 | 48;
            if (z4) {
                if (c) {
                    i9 = 46;
                } else {
                    i9 = 28;
                }
            } else {
                i9 = b + 68;
            }
            float f6 = i9;
            if (z4) {
                f4 = b + 68;
            } else {
                if (c) {
                    i11 = 46;
                }
                f4 = i11;
            }
            kuaVar.setLayoutParams(b1f.d(-1, 20.0f, i13, f6, 34.5f, f4, 0.0f));
        } else {
            ImageView imageView2 = this.h;
            if (imageView2 != null) {
                if (imageView2.getVisibility() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z5 = jh6.a0;
                if (z5) {
                    i = 5;
                } else {
                    i = 3;
                }
                int i14 = i | 48;
                if (z5) {
                    if (z2) {
                        i2 = 54;
                    } else {
                        i2 = 28;
                    }
                } else {
                    i2 = b + 68;
                }
                float f7 = i2;
                if (charSequence2 != null && charSequence2.length() <= 0) {
                    f = 20.5f;
                } else {
                    f = 11.5f;
                }
                if (jh6.a0) {
                    i3 = b + 68;
                } else if (z2) {
                    i3 = 54;
                } else {
                    i3 = 28;
                }
                kuaVar2.setLayoutParams(b1f.d(-1, 20.0f, i14, f7, f, i3, 0.0f));
                boolean z6 = jh6.a0;
                if (z6) {
                    i10 = 5;
                }
                int i15 = i10 | 48;
                if (z6) {
                    if (z2) {
                        i4 = 54;
                    } else {
                        i4 = 28;
                    }
                } else {
                    i4 = b + 68;
                }
                float f8 = i4;
                if (z6) {
                    f2 = b + 68;
                } else {
                    if (z2) {
                        i11 = 54;
                    }
                    f2 = i11;
                }
                kuaVar.setLayoutParams(b1f.d(-1, 20.0f, i15, f8, 34.5f, f2, 0.0f));
            }
        }
        this.G = z;
        setWillNotDraw(true ^ z);
        d(0);
    }

    public final void d(int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ip6.d(int):void");
    }

    public lf0 getAvatarImageView() {
        return this.a;
    }

    public Object getCurrentObject() {
        return this.n;
    }

    public zeb getStoryAvatarParams() {
        return this.O;
    }

    public TL_stories.StoryItem getStoryItem() {
        return this.r;
    }

    public long getUserId() {
        TLObject tLObject = this.n;
        if (tLObject instanceof TLRPC.User) {
            return ((TLRPC.User) tLObject).id;
        }
        return 0L;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        Paint paint;
        if (this.G) {
            int i2 = this.L;
            if (i2 >= 0) {
                jwb.k0.setColor(jwb.w0(i2, this.d));
            }
            if (jh6.a0) {
                M = 0.0f;
            } else {
                M = am.M(68.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (jh6.a0) {
                i = am.M(68.0f);
            } else {
                i = 0;
            }
            float f2 = measuredWidth - i;
            float measuredHeight2 = getMeasuredHeight() - 1;
            if (this.L >= 0) {
                paint = jwb.k0;
            } else {
                paint = jwb.j0;
            }
            canvas.drawLine(f, measuredHeight, f2, measuredHeight2, paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(64.0f) + (this.G ? 1 : 0), 1073741824));
    }

    public void setCustomImageVisible(boolean z) {
        int i;
        ImageView imageView = this.h;
        if (imageView == null) {
            return;
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
    }

    public void setCustomRightImage(int i) {
        int i2;
        ImageView imageView = new ImageView(getContext());
        this.h = imageView;
        imageView.setImageResource(i);
        this.h.setScaleType(ImageView.ScaleType.CENTER);
        hxb.s(this.h, jwb.bh, this.d, PorterDuff.Mode.MULTIPLY);
        ImageView imageView2 = this.h;
        if (jh6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        addView(imageView2, b1f.e(52, 64, i2 | 48));
    }

    public void setDelegate(hp6 hp6Var) {
        this.M = hp6Var;
    }

    public void setDividerColor(int i) {
        this.L = i;
    }

    public void setIsAdmin(boolean z) {
        this.F = z;
    }

    public void setNameColor(int i) {
        kua kuaVar = this.b;
        hxb.q(kuaVar);
        kuaVar.setTextColor(i);
    }

    @Override
    public final void updateColors() {
        try {
            b();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
