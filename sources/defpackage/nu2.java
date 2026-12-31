package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
public final class nu2 extends e implements ss7, gr5 {
    public rre H;
    public lu2 I;
    public rre J;
    public pf7 K;
    public long L;
    public boolean M;
    public boolean N;
    public boolean O;
    public String P;
    public String Q;
    public String R;
    public mu2 S;
    public final hr5 T;
    public TLRPC.FileLocation U;
    public byte V;
    public byte W;
    public TLRPC.Photo X;
    public wf0 Y;
    public FrameLayout Z;
    public soa a;
    public pgf a0;
    public zv3 b;
    public boolean b0;
    public zv3 c;
    public boolean c0;
    public zv3 d;
    public z77 d0;
    public wf0 e;
    public TextView f;
    public TextView h;
    public nd0 n;
    public final wue r;
    public RadialProgressView s;
    public i91 w;
    public AnimatorSet x;
    public rre y;

    public nu2(Bundle bundle, wue wueVar) {
        super(bundle);
        this.b0 = false;
        this.c0 = true;
        this.r = wueVar;
        this.T = new hr5(0, true, true);
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final void D(final k1c k1cVar, final k1c k1cVar2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final dbd dbdVar) {
        pm.h3(new Runnable() {
            @Override
            public final void run() {
                nu2.this.m0(photoSize2, k1cVar, k1cVar2, photoSize, dbdVar, d, z);
            }
        });
    }

    @Override
    public final void M(float f) {
        RadialProgressView radialProgressView = this.s;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override
    public final void V(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.s;
        if (radialProgressView == null) {
            return;
        }
        this.W = this.V;
        radialProgressView.setProgress(0.0f);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.O7));
        hashSet.add(Integer.valueOf(ave.N7));
        hashSet.add(Integer.valueOf(ave.M7));
        hashSet.add(Integer.valueOf(ave.L7));
        hashSet.add(Integer.valueOf(ave.K7));
        hashSet.add(Integer.valueOf(ave.J7));
        hashSet.add(Integer.valueOf(ave.I7));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.f6));
        hashSet.add(Integer.valueOf(ave.e6));
        hashSet.add(Integer.valueOf(ave.B6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
    }

    @Override
    public final void b0() {
        pm.h3(new du2(this, (byte) 1));
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        float f;
        float f2;
        int i7;
        float f3;
        float f4;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        boolean z = this.M;
        poa poaVar = this.simpleActionBar;
        if (z) {
            poaVar.setTitle(rf6.M0(2131747884, null));
        } else {
            poaVar.setTitle(rf6.M0(2131751205, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ju2(this));
        poa poaVar2 = this.simpleActionBar;
        if (this.M) {
            i = 2131751676;
        } else {
            i = 2131745475;
        }
        this.a = poaVar2.D(1, rf6.M0(i, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Z = frameLayout2;
        int i8 = ave.X5;
        wue wueVar = this.r;
        bwe.h(i8, wueVar, frameLayout2);
        wf0 wf0Var = new wf0(context);
        this.e = wf0Var;
        wf0Var.setRoundRadius(pm.M(32.0f));
        FrameLayout frameLayout3 = this.Z;
        wf0 wf0Var2 = this.e;
        int i9 = 3;
        if (rf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout3.addView(wf0Var2, g2i.d(64, 64.0f, i2 | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        i91 i91Var = new i91(this, context, paint, (byte) 5);
        this.w = i91Var;
        FrameLayout frameLayout4 = this.Z;
        if (rf6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        frameLayout4.addView(i91Var, g2i.d(64, 64.0f, i3 | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(pm.M(30.0f));
        this.s.setProgressColor(-1);
        this.s.setNoProgress(false);
        FrameLayout frameLayout5 = this.Z;
        RadialProgressView radialProgressView2 = this.s;
        if (rf6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        frameLayout5.addView(radialProgressView2, g2i.d(64, 64.0f, i4 | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        p0(false, false);
        TextView textView = new TextView(context);
        this.f = textView;
        bwe.X(textView, ave.A6, wueVar);
        this.f.setTextSize(1, 18.0f);
        this.f.setLines(1);
        this.f.setMaxLines(1);
        this.f.setSingleLine(true);
        TextView textView2 = this.f;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        TextView textView3 = this.f;
        if (rf6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        textView3.setGravity(i5);
        this.f.setTypeface(pm.o());
        FrameLayout frameLayout6 = this.Z;
        TextView textView4 = this.f;
        boolean z2 = rf6.a0;
        if (z2) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        int i10 = i6 | 48;
        if (z2) {
            f = 0.0f;
        } else {
            f = 94.0f;
        }
        if (z2) {
            f2 = 94.0f;
        } else {
            f2 = 0.0f;
        }
        TextView m = qp8.m(frameLayout6, textView4, g2i.d(-2, -2.0f, i10, f, 25.66f, f2, 0.0f), context);
        this.h = m;
        bwe.X(m, ave.u6, wueVar);
        this.h.setTextSize(1, 14.0f);
        this.h.setLines(1);
        this.h.setMaxLines(1);
        this.h.setSingleLine(true);
        this.h.setEllipsize(truncateAt);
        TextView textView5 = this.h;
        if (rf6.a0) {
            i7 = 5;
        } else {
            i7 = 3;
        }
        textView5.setGravity(i7);
        FrameLayout frameLayout7 = this.Z;
        TextView textView6 = this.h;
        boolean z3 = rf6.a0;
        if (z3) {
            i9 = 5;
        }
        int i11 = i9 | 48;
        if (z3) {
            f3 = 0.0f;
        } else {
            f3 = 94.0f;
        }
        if (z3) {
            f4 = 94.0f;
        } else {
            f4 = 0.0f;
        }
        frameLayout7.addView(textView6, g2i.d(-2, -2.0f, i11, f3, 49.66f, f4, 0.0f));
        zv3 zv3Var = new zv3(context, rf6.M0(2131750612, null), false, false, -1, this.r);
        this.b = zv3Var;
        zv3Var.d.setImeOptions(5);
        bwe.h(i8, wueVar, this.b);
        this.b.setDivider(true);
        this.b.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final nu2 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView7, int i12, KeyEvent keyEvent) {
                byte b = r2;
                nu2 nu2Var = this.b;
                switch (b) {
                    case 0:
                        if (i12 != 5) {
                            return false;
                        }
                        nu2Var.c.d.requestFocus();
                        yv3 yv3Var = nu2Var.c.d;
                        yv3Var.setSelection(yv3Var.length());
                        return true;
                    case 1:
                        if (i12 == 6) {
                            nu2Var.a.performClick();
                        } else if (i12 != 5) {
                            return false;
                        } else {
                            nu2Var.d.d.requestFocus();
                            nu2Var.d.d.setSelection(nu2Var.c.d.length());
                        }
                        return true;
                    default:
                        if (i12 != 6) {
                            return false;
                        }
                        nu2Var.a.performClick();
                        return true;
                }
            }
        });
        this.b.d.setOnFocusChangeListener(new Object());
        this.b.setText(this.Q);
        zv3 zv3Var2 = new zv3(context, rf6.M0(2131748668, null), false, false, -1, this.r);
        this.c = zv3Var2;
        zv3Var2.d.setImeOptions(5);
        bwe.h(i8, wueVar, this.c);
        this.c.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final nu2 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView7, int i12, KeyEvent keyEvent) {
                byte b = r2;
                nu2 nu2Var = this.b;
                switch (b) {
                    case 0:
                        if (i12 != 5) {
                            return false;
                        }
                        nu2Var.c.d.requestFocus();
                        yv3 yv3Var = nu2Var.c.d;
                        yv3Var.setSelection(yv3Var.length());
                        return true;
                    case 1:
                        if (i12 == 6) {
                            nu2Var.a.performClick();
                        } else if (i12 != 5) {
                            return false;
                        } else {
                            nu2Var.d.d.requestFocus();
                            nu2Var.d.d.setSelection(nu2Var.c.d.length());
                        }
                        return true;
                    default:
                        if (i12 != 6) {
                            return false;
                        }
                        nu2Var.a.performClick();
                        return true;
                }
            }
        });
        this.c.setText(this.R);
        zv3 zv3Var3 = new zv3(context, rf6.M0(2131754388, null), true, true, getMessagesController().r4.L.f(), this.r);
        this.d = zv3Var3;
        bwe.G(zv3Var3.d, ave.Rc, wueVar);
        this.d.d.setImeOptions(6);
        bwe.h(i8, wueVar, this.d);
        this.d.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final nu2 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView7, int i12, KeyEvent keyEvent) {
                byte b = r2;
                nu2 nu2Var = this.b;
                switch (b) {
                    case 0:
                        if (i12 != 5) {
                            return false;
                        }
                        nu2Var.c.d.requestFocus();
                        yv3 yv3Var = nu2Var.c.d;
                        yv3Var.setSelection(yv3Var.length());
                        return true;
                    case 1:
                        if (i12 == 6) {
                            nu2Var.a.performClick();
                        } else if (i12 != 5) {
                            return false;
                        } else {
                            nu2Var.d.d.requestFocus();
                            nu2Var.d.d.setSelection(nu2Var.c.d.length());
                        }
                        return true;
                    default:
                        if (i12 != 6) {
                            return false;
                        }
                        nu2Var.a.performClick();
                        return true;
                }
            }
        });
        if (!this.M) {
            final s8d b2 = getMessagesController().b2(Long.valueOf(this.L));
            rre rreVar = new rre(context, wueVar);
            this.y = rreVar;
            rreVar.o(2131232062, rf6.a0(null, null, 2131743811, b2.first_name), true);
            this.y.setBackground(ave.K0(wueVar, true));
            rre rreVar2 = this.y;
            int i12 = ave.p6;
            int i13 = ave.o6;
            rreVar2.g(i12, i13);
            final a79 a79Var = new a79(2131624153, pm.M(50.0f), pm.M(50.0f), false, null);
            this.y.e.setTranslationX(-pm.M(8.0f));
            this.y.e.setAnimation(a79Var);
            this.y.setOnClickListener(new View.OnClickListener(this) {
                public final nu2 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    boolean z4;
                    boolean z5;
                    byte b = r4;
                    TLRPC.FileLocation fileLocation = null;
                    final a79 a79Var2 = a79Var;
                    s8d s8dVar = b2;
                    final nu2 nu2Var = this.b;
                    switch (b) {
                        case 0:
                            nu2Var.V = (byte) 1;
                            hr5 hr5Var = nu2Var.T;
                            hr5Var.P = s8dVar;
                            q9d q9dVar = s8dVar.photo;
                            if (q9dVar != null) {
                                fileLocation = q9dVar.photo_small;
                            }
                            if (fileLocation != null) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            hr5Var.n(z4, new ud((byte) 10), new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b3 = r3;
                                    a79 a79Var3 = a79Var2;
                                    nu2 nu2Var2 = nu2Var;
                                    switch (b3) {
                                        case 0:
                                            if (!nu2Var2.T.g()) {
                                                a79Var3.L(86);
                                                nu2Var2.H.e.d();
                                                return;
                                            }
                                            a79Var3.J(0, false, false);
                                            return;
                                        default:
                                            if (!nu2Var2.T.g()) {
                                                a79Var3.L(85);
                                                nu2Var2.y.e.d();
                                                return;
                                            }
                                            a79Var3.J(0, false, false);
                                            return;
                                    }
                                }
                            }, 2);
                            a79Var2.I(0);
                            a79Var2.L(43);
                            nu2Var.y.e.d();
                            return;
                        default:
                            nu2Var.V = (byte) 2;
                            hr5 hr5Var2 = nu2Var.T;
                            hr5Var2.P = s8dVar;
                            q9d q9dVar2 = s8dVar.photo;
                            if (q9dVar2 != null) {
                                fileLocation = q9dVar2.photo_small;
                            }
                            if (fileLocation != null) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            hr5Var2.n(z5, new ud((byte) 10), new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b3 = r3;
                                    a79 a79Var3 = a79Var2;
                                    nu2 nu2Var2 = nu2Var;
                                    switch (b3) {
                                        case 0:
                                            if (!nu2Var2.T.g()) {
                                                a79Var3.L(86);
                                                nu2Var2.H.e.d();
                                                return;
                                            }
                                            a79Var3.J(0, false, false);
                                            return;
                                        default:
                                            if (!nu2Var2.T.g()) {
                                                a79Var3.L(85);
                                                nu2Var2.y.e.d();
                                                return;
                                            }
                                            a79Var3.J(0, false, false);
                                            return;
                                    }
                                }
                            }, 1);
                            a79Var2.I(0);
                            a79Var2.L(43);
                            nu2Var.H.e.d();
                            return;
                    }
                }
            });
            rre rreVar3 = new rre(context, wueVar);
            this.H = rreVar3;
            rreVar3.o(2131232062, rf6.a0(null, null, 2131743092, b2.first_name), false);
            this.H.setBackground(ave.K0(wueVar, true));
            this.H.g(i12, i13);
            final a79 a79Var2 = new a79(2131623965, pm.M(50.0f), pm.M(50.0f), false, null);
            this.H.e.setTranslationX(-pm.M(8.0f));
            this.H.e.setAnimation(a79Var2);
            this.H.setOnClickListener(new View.OnClickListener(this) {
                public final nu2 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    boolean z4;
                    boolean z5;
                    byte b = r4;
                    TLRPC.FileLocation fileLocation = null;
                    final a79 a79Var22 = a79Var2;
                    s8d s8dVar = b2;
                    final nu2 nu2Var = this.b;
                    switch (b) {
                        case 0:
                            nu2Var.V = (byte) 1;
                            hr5 hr5Var = nu2Var.T;
                            hr5Var.P = s8dVar;
                            q9d q9dVar = s8dVar.photo;
                            if (q9dVar != null) {
                                fileLocation = q9dVar.photo_small;
                            }
                            if (fileLocation != null) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            hr5Var.n(z4, new ud((byte) 10), new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b3 = r3;
                                    a79 a79Var3 = a79Var22;
                                    nu2 nu2Var2 = nu2Var;
                                    switch (b3) {
                                        case 0:
                                            if (!nu2Var2.T.g()) {
                                                a79Var3.L(86);
                                                nu2Var2.H.e.d();
                                                return;
                                            }
                                            a79Var3.J(0, false, false);
                                            return;
                                        default:
                                            if (!nu2Var2.T.g()) {
                                                a79Var3.L(85);
                                                nu2Var2.y.e.d();
                                                return;
                                            }
                                            a79Var3.J(0, false, false);
                                            return;
                                    }
                                }
                            }, 2);
                            a79Var22.I(0);
                            a79Var22.L(43);
                            nu2Var.y.e.d();
                            return;
                        default:
                            nu2Var.V = (byte) 2;
                            hr5 hr5Var2 = nu2Var.T;
                            hr5Var2.P = s8dVar;
                            q9d q9dVar2 = s8dVar.photo;
                            if (q9dVar2 != null) {
                                fileLocation = q9dVar2.photo_small;
                            }
                            if (fileLocation != null) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            hr5Var2.n(z5, new ud((byte) 10), new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b3 = r3;
                                    a79 a79Var3 = a79Var22;
                                    nu2 nu2Var2 = nu2Var;
                                    switch (b3) {
                                        case 0:
                                            if (!nu2Var2.T.g()) {
                                                a79Var3.L(86);
                                                nu2Var2.H.e.d();
                                                return;
                                            }
                                            a79Var3.J(0, false, false);
                                            return;
                                        default:
                                            if (!nu2Var2.T.g()) {
                                                a79Var3.L(85);
                                                nu2Var2.y.e.d();
                                                return;
                                            }
                                            a79Var3.J(0, false, false);
                                            return;
                                    }
                                }
                            }, 1);
                            a79Var22.I(0);
                            a79Var22.L(43);
                            nu2Var.H.e.d();
                            return;
                    }
                }
            });
            this.Y = new wf0(context);
            this.I = new lu2(this, context, wueVar);
            nd0 nd0Var = this.n;
            if (nd0Var == null) {
                nd0Var = new nd0(0, b2);
                this.n = nd0Var;
            }
            this.Y.g(b2.photo, nd0Var);
            this.I.addView(this.Y, g2i.d(30, 30.0f, 16, 21.0f, 0.0f, 21.0f, 0.0f));
            this.I.k(rf6.M0(2131745616, null), false);
            this.I.getImageView().setVisibility(0);
            this.I.setBackground(ave.K0(wueVar, true));
            this.I.g(i12, i13);
            this.I.setOnClickListener(new b0(this, context, b2, (byte) 26));
            rre rreVar4 = new rre(context, wueVar);
            this.J = rreVar4;
            rreVar4.o(2131231780, rf6.a0(null, null, 2131743091, new Object[0]), false);
            this.J.setBackground(ave.K0(wueVar, true));
            this.J.g(i12, i13);
            this.J.setNeedDivider(true);
            this.J.e.setTranslationX(pm.M(4.0f));
            this.J.setOnClickListener(new sc1(this, b2, (byte) 23));
            t8d c2 = getMessagesController().c2(this.L);
            if (c2 != null) {
                TLRPC.Photo photo = c2.profile_photo;
                this.X = photo;
                if (photo == null) {
                    this.X = c2.fallback_photo;
                }
            }
            r0();
        }
        pgf pgfVar = new pgf(this, new z82(this, (byte) 10), new mm2(this, (byte) 2), null);
        this.a0 = pgfVar;
        pgfVar.z1();
        this.a0.setSectionsDrawBackground(true);
        this.a0.setOnScrollListener(new ak1(this, frameLayout, (byte) 2));
        frameLayout.addView(this.a0, g2i.e(-1, -1, 119));
        if (this.M && this.O) {
            this.b0 = true;
        }
        this.a0.j3.O(false);
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        pf7 pf7Var;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = gg7.A5;
            if ((intValue & 2) != 0 || (intValue & 4) != 0) {
                q0();
            }
        } else if (i == ws7.k3 && (pf7Var = (pf7) objArr[0]) == this.K) {
            ArrayList arrayList = new ArrayList(pf7Var.b);
            int i4 = 0;
            while (i4 < arrayList.size()) {
                if (arrayList.get(i4) == null) {
                    arrayList.remove(i4);
                    i4--;
                }
                i4++;
            }
            if (arrayList.size() > 0) {
                this.X = (TLRPC.Photo) arrayList.get(0);
                r0();
            }
        }
    }

    @Override
    public final boolean e() {
        if (this.W != 1) {
            return true;
        }
        return false;
    }

    @Override
    public final li8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.a0;
    }

    @Override
    public final wue getResourceProvider() {
        return this.r;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final String i0() {
        s8d b2 = getMessagesController().b2(Long.valueOf(this.L));
        if (b2 != null && !TextUtils.isEmpty(b2.phone)) {
            return b2.phone;
        }
        return this.P;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(elb elbVar) {
        ?? tLMethod = new TLMethod();
        tLMethod.id = getMessagesController().s1(this.L);
        tLMethod.birthday = elbVar;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new hg(this, (byte) 15));
    }

    public final void k0(s8d s8dVar) {
        this.U = null;
        o0(null, null, null, null, null, 0.0d, 2);
        s8d b2 = getMessagesController().b2(Long.valueOf(this.L));
        b2.photo.personal = false;
        t8d c2 = gg7.w1(this.currentAccount).c2(this.L);
        if (c2 != null) {
            c2.personal_photo = null;
            c2.flags &= -2097153;
            getMessagesStorage().r2(c2, true);
        }
        TLRPC.Photo photo = this.X;
        if (photo != null) {
            b2.photo.photo_id = photo.id;
            ArrayList<TLRPC.PhotoSize> arrayList = photo.sizes;
            TLRPC.PhotoSize y = le4.y(arrayList, 100, false, null, false);
            TLRPC.PhotoSize y2 = le4.y(arrayList, 1000, false, null, false);
            if (y != null) {
                b2.photo.photo_small = y.location;
            }
            if (y2 != null) {
                b2.photo.photo_big = y2.location;
            }
        } else {
            b2.photo = null;
            b2.flags &= -33;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(s8dVar);
        getMessagesStorage().s1(arrayList2, null, false, true);
        r0();
        getNotificationCenter().k(ws7.e0, new Object[0]);
        getNotificationCenter().k(2, 2);
    }

    public final void l0() {
        if (this.d0 != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(this.d0.j1()));
            ws7.f(this.currentAccount).k(ws7.v, arrayList, 0L, Boolean.FALSE);
        }
    }

    public final void m0(TLRPC.PhotoSize photoSize, k1c k1cVar, k1c k1cVar2, TLRPC.PhotoSize photoSize2, dbd dbdVar, double d, boolean z) {
        boolean z2;
        hr5 hr5Var = this.T;
        if (hr5Var.X) {
            return;
        }
        byte b = this.W;
        if (b == 2) {
            this.U = photoSize.location;
        } else if (b == 1 && getParentLayout() != null) {
            fo5 parentLayout = getParentLayout();
            e lastFragment = getParentLayout().getLastFragment();
            List fragmentStack = lastFragment.getParentLayout().getFragmentStack();
            ArrayList arrayList = new ArrayList();
            int size = parentLayout.getFragmentStack().size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                e eVar = (e) fragmentStack.get(size);
                if (eVar instanceof wu1) {
                    wu1 wu1Var = (wu1) eVar;
                    e eVar2 = lastFragment;
                    if (wu1Var.a() == this.L && wu1Var.k4 == 0) {
                        wu1Var.Db(false, null);
                        int size2 = arrayList.size() - 1;
                        while (size2 >= 0) {
                            e eVar3 = eVar2;
                            if (arrayList.get(size2) != eVar3) {
                                ((e) arrayList.get(size2)).removeSelfFromStack();
                            }
                            size2--;
                            eVar2 = eVar3;
                        }
                        eVar2.finishFragment();
                    } else {
                        lastFragment = eVar2;
                    }
                }
                arrayList.add((e) fragmentStack.get(size));
                size--;
            }
        }
        if (k1cVar == null && k1cVar2 == null) {
            this.e.n(tq5.e(this.U), "50_50", this.n, getMessagesController().b2(Long.valueOf(this.L)));
            if (this.W == 2) {
                p0(true, false);
            } else {
                fac facVar = new fac();
                hba.B(this.currentAccount);
                facVar.random_id = hba.D();
                facVar.dialog_id = this.L;
                facVar.unread = true;
                facVar.out = true;
                int i = getUserConfig().i();
                facVar.id = i;
                facVar.local_id = i;
                ?? tLObject = new TLObject();
                facVar.from_id = tLObject;
                tLObject.user_id = getUserConfig().e();
                facVar.flags |= 256;
                ?? tLObject2 = new TLObject();
                facVar.peer_id = tLObject2;
                tLObject2.user_id = this.L;
                facVar.date = getConnectionsManager().getCurrentTime();
                gac gacVar = new gac();
                facVar.action = gacVar;
                TLRPC.TL_photo tL_photo = new TLRPC.TL_photo();
                gacVar.photo = tL_photo;
                tL_photo.sizes.add(photoSize);
                gacVar.photo.sizes.add(photoSize2);
                gacVar.video = z;
                gacVar.photo.file_reference = new byte[0];
                ArrayList arrayList2 = new ArrayList();
                z77 z77Var = new z77(this.currentAccount, facVar, false, false);
                this.d0 = z77Var;
                arrayList2.add(z77Var);
                new ArrayList().add(facVar);
                gg7.w1(this.currentAccount).E5(0, this.L, arrayList2);
                getMessagesController().t4.put(facVar.local_id, hr5Var);
            }
        } else {
            s8d b2 = getMessagesController().b2(Long.valueOf(this.L));
            if (this.d0 == null && b2 != null) {
                if (k1cVar2 != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                b2.flags |= 32;
                ?? tLObject3 = new TLObject();
                b2.photo = tLObject3;
                tLObject3.personal = true;
                tLObject3.photo_id = 0L;
                tLObject3.has_video = z2;
                if (photoSize != null) {
                    tLObject3.photo_small = photoSize.location;
                }
                if (photoSize2 != null) {
                    tLObject3.photo_big = photoSize2.location;
                }
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(b2);
                getMessagesStorage().s1(arrayList3, null, false, true);
                getNotificationCenter().k(ws7.e0, new Object[0]);
                ws7 notificationCenter = getNotificationCenter();
                int i2 = gg7.A5;
                notificationCenter.k(2, 2);
            }
            o0(this.U, photoSize2.location, k1cVar, k1cVar2, dbdVar, d, this.W);
            p0(false, true);
        }
        r0();
    }

    public final void n0(TLRPC.FileLocation fileLocation, k1c k1cVar, TLObject tLObject, TLRPC.FileLocation fileLocation2, int i) {
        if (this.d0 == null) {
            if ((fileLocation != null || k1cVar != null) && tLObject != null) {
                jsd jsdVar = (jsd) tLObject;
                ArrayList<TLRPC.PhotoSize> arrayList = jsdVar.photo.sizes;
                s8d b2 = getMessagesController().b2(Long.valueOf(this.L));
                t8d c2 = gg7.w1(this.currentAccount).c2(this.L);
                if (c2 != null) {
                    c2.personal_photo = jsdVar.photo;
                    c2.flags |= 2097152;
                    getMessagesStorage().r2(c2, true);
                }
                if (b2 != null) {
                    TLRPC.PhotoSize y = le4.y(arrayList, 100, false, null, false);
                    TLRPC.PhotoSize y2 = le4.y(arrayList, 1000, false, null, false);
                    if (y != null && fileLocation != null) {
                        le4.I(this.currentAccount);
                        File M = le4.M(y, null, true, true);
                        le4.I(this.currentAccount);
                        le4.M(fileLocation, null, true, true).renameTo(M);
                        StringBuilder sb = new StringBuilder();
                        sb.append(fileLocation.volume_id);
                        sb.append("_");
                        String l = loa.l(sb, fileLocation.local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(y.location.volume_id);
                        sb2.append("_");
                        sq5.z().P(l, loa.l(sb2, y.location.local_id, "@50_50"), tq5.l(this.currentAccount, 1, b2));
                    }
                    if (y2 != null && fileLocation2 != null) {
                        le4.I(this.currentAccount);
                        File M2 = le4.M(y2, null, true, true);
                        le4.I(this.currentAccount);
                        le4.M(fileLocation2, null, true, true).renameTo(M2);
                    }
                    ze8.a(jsdVar.photo, b2, true);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(b2);
                    getMessagesStorage().s1(arrayList2, null, false, true);
                    getMessagesController().W0(this.L);
                    getNotificationCenter().k(ws7.e0, new Object[0]);
                    getNotificationCenter().k(2, 2);
                    if (getParentActivity() != null) {
                        if (i == 2) {
                            j41.b0(this).V(arrayList2, pm.X2(rf6.a0("UserCustomPhotoSeted", null, 2131743156, b2.first_name)), null, null).j();
                        } else {
                            j41.b0(this).V(arrayList2, pm.X2(rf6.a0("UserCustomPhotoSeted", null, 2131743156, b2.first_name)), null, null).j();
                        }
                    }
                }
                this.U = null;
                r0();
            }
        }
    }

    public final void o0(final TLRPC.FileLocation fileLocation, final TLRPC.FileLocation fileLocation2, k1c k1cVar, final k1c k1cVar2, dbd dbdVar, double d, final int i) {
        ?? tLMethod = new TLMethod();
        tLMethod.user_id = getMessagesController().s1(this.L);
        if (k1cVar != null) {
            tLMethod.file = k1cVar;
            tLMethod.flags |= 1;
        }
        if (k1cVar2 != null) {
            tLMethod.video = k1cVar2;
            int i2 = tLMethod.flags;
            tLMethod.video_start_ts = d;
            tLMethod.flags = i2 | 6;
        }
        if (dbdVar != null) {
            tLMethod.flags |= 32;
            tLMethod.video_emoji_markup = dbdVar;
        }
        if (i == 1) {
            tLMethod.suggest = true;
            tLMethod.flags |= 8;
        } else {
            tLMethod.save = true;
            tLMethod.flags |= 16;
        }
        getConnectionsManager().sendRequest(tLMethod, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, jxb jxbVar) {
                pm.h3(new gu2(nu2.this, fileLocation, k1cVar2, tLObject, fileLocation2, i));
            }
        });
    }

    @Override
    public final boolean onFragmentCreate() {
        s8d s8dVar;
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, ws7.k3);
        this.L = getArguments().getLong("user_id", 0L);
        this.P = getArguments().getString("phone");
        this.Q = getArguments().getString("first_name_card");
        this.R = getArguments().getString("last_name_card");
        this.M = getArguments().getBoolean("addContact", false);
        this.N = getArguments().getBoolean("focus_notes", false);
        SharedPreferences sharedPreferences = gg7.w1(this.currentAccount).c4;
        this.O = sharedPreferences.getBoolean("dialog_bar_exception" + this.L, false);
        if (this.L != 0) {
            s8dVar = getMessagesController().b2(Long.valueOf(this.L));
        } else {
            s8dVar = null;
        }
        hr5 hr5Var = this.T;
        if (hr5Var != null) {
            hr5Var.a = this;
            hr5Var.b = this;
        }
        this.K = gg7.w1(this.currentAccount).W0(this.L);
        if (s8dVar == null || !super.onFragmentCreate()) {
            return false;
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ws7.k3);
        hr5 hr5Var = this.T;
        if (hr5Var != null) {
            hr5Var.c();
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        this.T.i();
    }

    @Override
    public final void onResume() {
        super.onResume();
        q0();
        this.T.k();
    }

    @Override
    public final void onThemeColorsChanged() {
        s8d b2;
        try {
            super.onThemeColorsChanged();
            if (this.e != null && (b2 = getMessagesController().b2(Long.valueOf(this.L))) != null) {
                this.n.p(b2);
                this.e.invalidate();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void p0(boolean z, boolean z2) {
        if (this.s == null) {
            return;
        }
        AnimatorSet animatorSet = this.x;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.x = null;
        }
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.x = animatorSet2;
            RadialProgressView radialProgressView = this.s;
            if (z) {
                radialProgressView.setVisibility(0);
                this.w.setVisibility(0);
                AnimatorSet animatorSet3 = this.x;
                RadialProgressView radialProgressView2 = this.s;
                Property property = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView2, property, 1.0f), ObjectAnimator.ofFloat(this.w, property, 1.0f));
            } else {
                Property property2 = View.ALPHA;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView, property2, 0.0f), ObjectAnimator.ofFloat(this.w, property2, 0.0f));
            }
            this.x.setDuration(180L);
            this.x.addListener(new a8(this, z, (byte) 23));
            this.x.start();
            return;
        }
        RadialProgressView radialProgressView3 = this.s;
        if (z) {
            radialProgressView3.setAlpha(1.0f);
            this.s.setVisibility(0);
            this.w.setAlpha(1.0f);
            this.w.setVisibility(0);
            return;
        }
        radialProgressView3.setAlpha(0.0f);
        this.s.setVisibility(4);
        this.w.setAlpha(0.0f);
        this.w.setVisibility(4);
    }

    public final void q0() {
        s8d b2;
        if (this.f != null && (b2 = getMessagesController().b2(Long.valueOf(this.L))) != null) {
            boolean isEmpty = TextUtils.isEmpty(i0());
            TextView textView = this.f;
            if (isEmpty) {
                textView.setText(rf6.M0(2131748011, null));
            } else {
                oc8 g = oc8.g();
                textView.setText(g.f("+" + i0()));
            }
            this.h.setText(rf6.d0(this.currentAccount, b2, null, null));
            if (this.U == null) {
                wf0 wf0Var = this.e;
                nd0 nd0Var = new nd0(0, b2);
                this.n = nd0Var;
                wf0Var.g(b2, nd0Var);
            }
        }
    }

    public final void r0() {
        TLRPC.Photo photo;
        if (this.M) {
            return;
        }
        s8d b2 = getMessagesController().b2(Long.valueOf(this.L));
        q9d q9dVar = b2.photo;
        if (q9dVar != null && q9dVar.personal && (photo = this.X) != null) {
            this.Y.n(tq5.j(le4.y(photo.sizes, 1000, false, null, false), this.X), "50_50", this.n, null);
        }
        nd0 nd0Var = this.n;
        if (nd0Var == null) {
            nd0Var = new nd0(0, b2);
            this.n = nd0Var;
        }
        TLRPC.FileLocation fileLocation = this.U;
        wf0 wf0Var = this.e;
        if (fileLocation == null) {
            wf0Var.g(b2, nd0Var);
        } else {
            wf0Var.n(tq5.e(fileLocation), "50_50", this.n, getMessagesController().b2(Long.valueOf(this.L)));
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public nu2(Bundle bundle) {
        super(bundle);
        this.b0 = false;
        this.c0 = true;
        this.T = new hr5(0, true, true);
    }
}
