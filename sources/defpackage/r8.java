package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.Vibrator;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class r8 extends d6 {
    public final byte a;
    public final Object b;

    public r8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(int i) {
        String str;
        y57 y57Var;
        e31 b0;
        vna vnaVar;
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    ((u8) obj).finishFragment();
                    return;
                }
                return;
            case 1:
                if (i == -1) {
                    ((cs) obj).finishFragment();
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((hs) obj).finishFragment();
                    return;
                }
                return;
            case 3:
                i20 i20Var = (i20) obj;
                if (i == -1) {
                    i20Var.dismiss();
                    return;
                } else {
                    i20Var.K0(i);
                    return;
                }
            case 4:
                if (i == -1) {
                    ((ur9) obj).finishFragment();
                    return;
                }
                return;
            case 5:
                if (i == -1) {
                    ((w60) obj).finishFragment();
                    return;
                }
                return;
            case 6:
                dd0 dd0Var = (dd0) obj;
                if (i == -1) {
                    if (dd0Var.onBackPressed(true)) {
                        dd0Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    dd0Var.a0();
                    return;
                } else {
                    return;
                }
            case 7:
                dm0 dm0Var = (dm0) obj;
                HashSet hashSet = dm0Var.y;
                if (i == -1) {
                    if (dm0.b0(dm0Var).z()) {
                        dm0.c0(dm0Var).y();
                        hashSet.clear();
                        gl.e0(dm0Var.a, new bm0((byte) 0));
                        return;
                    }
                    dm0Var.finishFragment();
                    return;
                } else if (i == 2131296496) {
                    HashSet hashSet2 = new HashSet();
                    ArrayList arrayList = new ArrayList();
                    HashSet hashSet3 = new HashSet();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        int intValue = ((Integer) it.next()).intValue();
                        ArrayList arrayList2 = dm0Var.e.a;
                        int size = arrayList2.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 < size) {
                                Object obj2 = arrayList2.get(i4);
                                i4++;
                                y57Var = (y57) obj2;
                                if (y57Var == null || y57Var.e1() != intValue) {
                                }
                            } else {
                                y57Var = null;
                            }
                        }
                        cb cbVar = dm0Var.f;
                        if (cbVar != null && y57Var == null) {
                            ArrayList arrayList3 = cbVar.a;
                            int size2 = arrayList3.size();
                            int i5 = 0;
                            while (true) {
                                if (i5 < size2) {
                                    Object obj3 = arrayList3.get(i5);
                                    i5++;
                                    y57 y57Var2 = (y57) obj3;
                                    if (y57Var2 != null && y57Var2.e1() == intValue) {
                                        y57Var = y57Var2;
                                    }
                                }
                            }
                        }
                        if (y57Var != null) {
                            arrayList.add(y57Var);
                            hashSet3.add(Integer.valueOf(y57Var.e1()));
                            hashSet2.add(eb.a(y57Var));
                        }
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, dm0Var.getResourceProvider(), dm0Var.getParentActivity());
                    String G = sc6.G(hashSet3.size(), "DeleteOptionsTitle", new Object[0]);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = G;
                    if (hashSet3.size() == 1) {
                        str = "AreYouSureUnsaveSingleMessage";
                    } else {
                        str = "AreYouSureUnsaveFewMessages";
                    }
                    hdVar.U = sc6.N0(str);
                    alertDialog$Builder.j(sc6.M0(2131751555, null), new o(dm0Var, hashSet3, (byte) 18));
                    alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                    alertDialog$Builder.c(-1);
                    alertDialog$Builder.o();
                    return;
                } else if (i == 2131296500) {
                    dm0Var.f0();
                    return;
                } else {
                    return;
                }
            case 8:
                if (i == -1) {
                    ((vo0) obj).finishFragment();
                    return;
                }
                return;
            case 9:
                ((rr0) obj).e0(i);
                return;
            case 10:
                if (i == -1) {
                    ((at0) obj).finishFragment();
                    return;
                }
                return;
            case 11:
                if (i == -1) {
                    ((oy0) obj).dismiss();
                    return;
                }
                return;
            case 12:
                h41 h41Var = (h41) obj;
                if (i == -1) {
                    if (h41Var.onBackPressed(true)) {
                        h41Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    h41Var.i0();
                    return;
                } else {
                    return;
                }
            case 13:
                if (i == -1) {
                    ((e61) obj).finishFragment();
                    return;
                }
                return;
            case 14:
                a71 a71Var = (a71) obj;
                if (i == -1) {
                    if (a71.X(a71Var).z()) {
                        e71 e71Var = a71Var.e0;
                        if (e71Var != null) {
                            e71Var.d();
                        }
                        m61 m61Var = a71Var.N;
                        if (m61Var != null) {
                            m61Var.f(false);
                            a71Var.N.e();
                            return;
                        }
                        return;
                    }
                    a71Var.finishFragment();
                    return;
                } else if (i == 1) {
                    a71Var.g0();
                    return;
                } else if (i == 3) {
                    a71Var.f0(false);
                    return;
                } else if (i == 4) {
                    a71Var.f0(true);
                    return;
                } else {
                    return;
                }
            case 15:
                l81 l81Var = (l81) obj;
                if (i == -1) {
                    if (l81Var.Q == 0 && l81Var.R == 0 && !l81Var.H) {
                        l81Var.finishFragment();
                        return;
                    }
                    l81Var.H = false;
                    l81Var.Q = 0;
                    l81Var.R = 0;
                    l81Var.B0();
                    l81Var.r0();
                    return;
                }
                return;
            case 16:
                k91 k91Var = (k91) obj;
                if (i == -1) {
                    vnaVar = ((e) k91Var).simpleActionBar;
                    if (vnaVar.z()) {
                        k91Var.c0(true);
                        return;
                    } else {
                        k91Var.finishFragment();
                        return;
                    }
                } else if (i == 2) {
                    k91Var.l0(false);
                    return;
                } else if (i == 3) {
                    k91Var.l0(true);
                    return;
                } else if (i == 4) {
                    k91Var.j0(false);
                    if (k91Var.s) {
                        b0 = e31.Y();
                    } else {
                        b0 = e31.b0(k91Var);
                    }
                    w21 J = b0.J(2131623990, gl.T2(sc6.M0(2131749205, null)), sc6.M0(2131743532, null), 5000, true, new fv0(this, (byte) 14));
                    J.j = 5000;
                    J.j();
                    return;
                } else {
                    return;
                }
            case 17:
                if (i == -1) {
                    ((na1) obj).finishFragment();
                    return;
                }
                return;
            case 18:
                ke1 ke1Var = (ke1) obj;
                if (i == -1) {
                    ke1Var.finishFragment();
                    return;
                } else if (i == 1 && ke1Var.a.getText().length() != 0) {
                    ke1Var.X();
                    ke1Var.finishFragment();
                    return;
                } else {
                    return;
                }
            case 19:
                xe1 xe1Var = (xe1) obj;
                if (i == -1) {
                    xe1Var.finishFragment();
                    return;
                } else if (i == 1) {
                    xe1Var.j0();
                    xe1Var.i0();
                    return;
                } else {
                    return;
                }
            case 20:
                if (i == -1) {
                    ((yf1) obj).finishFragment();
                    return;
                }
                return;
            case 21:
                yh1 yh1Var = (yh1) obj;
                if (i == -1) {
                    if (yh1Var.b >= yh1Var.Y0() && yh1Var.T0()) {
                        yh1Var.b1();
                        return;
                    } else {
                        yh1Var.finishFragment();
                        return;
                    }
                } else if (i == 1) {
                    FrameLayout frameLayout = (FrameLayout) yh1Var.getParentActivity().getWindow().getDecorView();
                    Bitmap createBitmap = Bitmap.createBitmap(frameLayout.getWidth(), frameLayout.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    yh1Var.M.setAlpha(0.0f);
                    frameLayout.draw(canvas);
                    yh1Var.M.setAlpha(1.0f);
                    Paint paint = new Paint(1);
                    paint.setColor(-16777216);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                    Paint paint2 = new Paint(1);
                    paint2.setFilterBitmap(true);
                    int[] iArr = new int[2];
                    yh1Var.M.getLocationInWindow(iArr);
                    float f = iArr[0];
                    float f2 = iArr[1];
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                    ih1 ih1Var = new ih1(yh1Var, yh1Var.getParentActivity(), canvas, (yh1Var.M.getMeasuredWidth() / 2.0f) + f, (yh1Var.M.getMeasuredHeight() / 2.0f) + f2, Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + gl.n, paint, createBitmap, paint2, f, f2, (byte) 0);
                    yh1Var.n0 = ih1Var;
                    ih1Var.setOnTouchListener(new p8((byte) 25));
                    yh1Var.o0 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    yh1Var.p0 = ofFloat;
                    ofFloat.addUpdateListener(new jh1(yh1Var, (byte) 0));
                    yh1Var.p0.addListener(new lb1(yh1Var, (byte) 4));
                    yh1Var.p0.setDuration(400L);
                    yh1Var.p0.setInterpolator(nt3.e);
                    yh1Var.p0.start();
                    frameLayout.addView(yh1Var.n0, new ViewGroup.LayoutParams(-1, -1));
                    gl.d3(new dh1(yh1Var, (byte) 1));
                    return;
                } else {
                    return;
                }
            case 22:
                ii1 ii1Var = (ii1) obj;
                long j = ii1Var.k0;
                zh1 zh1Var = ii1Var.x0;
                if (i == -1) {
                    if (ii1Var.t0) {
                        ii1Var.i0();
                        return;
                    } else {
                        ii1Var.finishFragment();
                        return;
                    }
                } else if (i == 1) {
                    int i6 = ii1Var.j0;
                    if (i6 == 0) {
                        if (ii1Var.getParentActivity() != null) {
                            if (ii1Var.t0) {
                                ii1Var.i0();
                                return;
                            } else if (ii1Var.d.a.length() == 0) {
                                Vibrator vibrator = (Vibrator) ii1Var.getParentActivity().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                }
                                gl.A3(ii1Var.d);
                                return;
                            } else {
                                ii1Var.t0 = true;
                                gl.e3(zh1Var, 200L);
                                if (!ii1Var.x.g()) {
                                    i3 = ((e) ii1Var).currentAccount;
                                    ii1Var.u0 = Integer.valueOf(ce7.s1(i3).S(ii1Var.d.getText().toString(), new ArrayList(), ii1Var.y.getText().toString(), 2, false, null, null, -1, ii1Var));
                                    return;
                                }
                                ii1Var.s0 = true;
                                return;
                            }
                        }
                        return;
                    } else if (i6 == 1) {
                        if (!ii1Var.c0) {
                            if (ii1Var.y.length() == 0) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ii1Var.getParentActivity());
                                String M0 = sc6.M0(2131752278, null);
                                hd hdVar2 = alertDialog$Builder2.a;
                                hdVar2.S = M0;
                                hdVar2.U = sc6.M0(2131752279, null);
                                alertDialog$Builder2.j(sc6.M0(2131751998, null), null);
                                ii1Var.showDialog(hdVar2);
                                return;
                            } else if (!ii1Var.b0) {
                                Vibrator vibrator2 = (Vibrator) ii1Var.getParentActivity().getSystemService("vibrator");
                                if (vibrator2 != null) {
                                    vibrator2.vibrate(200L);
                                }
                                gl.A3(ii1Var.W);
                                return;
                            } else {
                                gl.e3(zh1Var, 200L);
                                i2 = ((e) ii1Var).currentAccount;
                                ce7 s1 = ce7.s1(i2);
                                long j2 = ii1Var.k0;
                                String str2 = ii1Var.Z;
                                Runnable runnable = new Runnable(this) {
                                    public final r8 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void run() {
                                        byte b2 = r2;
                                        r8 r8Var = this.b;
                                        switch (b2) {
                                            case 0:
                                                ii1 ii1Var2 = (ii1) r8Var.b;
                                                ii1Var2.k0(false);
                                                zec zecVar = ii1Var2.v0;
                                                if (zecVar != null) {
                                                    zecVar.a(ii1Var2, Long.valueOf(ii1Var2.k0));
                                                    return;
                                                }
                                                return;
                                            default:
                                                ii1 ii1Var3 = (ii1) r8Var.b;
                                                ii1Var3.k0(false);
                                                zec zecVar2 = ii1Var3.v0;
                                                if (zecVar2 != null) {
                                                    zecVar2.a(ii1Var3, Long.valueOf(ii1Var3.k0));
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                };
                                Runnable runnable2 = new Runnable(this) {
                                    public final r8 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void run() {
                                        byte b2 = r2;
                                        r8 r8Var = this.b;
                                        switch (b2) {
                                            case 0:
                                                ii1 ii1Var2 = (ii1) r8Var.b;
                                                ii1Var2.k0(false);
                                                zec zecVar = ii1Var2.v0;
                                                if (zecVar != null) {
                                                    zecVar.a(ii1Var2, Long.valueOf(ii1Var2.k0));
                                                    return;
                                                }
                                                return;
                                            default:
                                                ii1 ii1Var3 = (ii1) r8Var.b;
                                                ii1Var3.k0(false);
                                                zec zecVar2 = ii1Var3.v0;
                                                if (zecVar2 != null) {
                                                    zecVar2.a(ii1Var3, Long.valueOf(ii1Var3.k0));
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                };
                                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                                tL_channels_updateUsername.channel = s1.h1(j2);
                                tL_channels_updateUsername.username = str2;
                                s1.getConnectionsManager().sendRequest(tL_channels_updateUsername, new cb7(s1, j2, str2, runnable, ii1Var, tL_channels_updateUsername, runnable2), 64);
                            }
                        } else {
                            zec zecVar = ii1Var.v0;
                            if (zecVar != null) {
                                zecVar.a(ii1Var, Long.valueOf(j));
                            }
                        }
                        if (ii1Var.v0 == null) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 2);
                            bundle.putLong("chatId", j);
                            bundle.putInt("chatType", 2);
                            ii1Var.presentFragment(new pd5(bundle), true);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            case 23:
                s12 s12Var = (s12) obj;
                k12 k12Var = s12Var.v2;
                if (i == -1) {
                    if (!k12Var.k()) {
                        s12Var.dismiss();
                        return;
                    }
                    return;
                }
                k12Var.x(i);
                return;
            case 24:
                z82 z82Var = (z82) obj;
                if (i == -1 && !z82Var.b0(true)) {
                    z82Var.finishFragment();
                    return;
                }
                return;
            case 25:
                m92 m92Var = (m92) obj;
                if (i == -1) {
                    if (m92Var.a0(true)) {
                        m92Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    m92Var.m0();
                    return;
                } else {
                    return;
                }
            case 26:
                if (i == -1) {
                    ((ua2) obj).finishFragment();
                    return;
                }
                return;
            case 27:
                if (i == -1) {
                    ((md2) obj).finishFragment();
                    return;
                }
                return;
            case 28:
                yd2 yd2Var = (yd2) obj;
                if (i == -1) {
                    if (yd2Var.a0(true)) {
                        yd2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    yd2Var.m0(true);
                    return;
                } else {
                    return;
                }
            default:
                kg2 kg2Var = (kg2) obj;
                if (i == -1) {
                    if (kg2Var.f0(true)) {
                        kg2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    kg2Var.x0();
                    return;
                } else {
                    return;
                }
        }
    }
}
