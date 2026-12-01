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
        z77 z77Var;
        p31 b0;
        lqa lqaVar;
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
                    ((bs) obj).finishFragment();
                    return;
                }
                return;
            case 2:
                if (i == -1) {
                    ((gs) obj).finishFragment();
                    return;
                }
                return;
            case 3:
                s20 s20Var = (s20) obj;
                if (i == -1) {
                    s20Var.dismiss();
                    return;
                } else {
                    s20Var.E0(i);
                    return;
                }
            case 4:
                if (i == -1) {
                    ((eu9) obj).finishFragment();
                    return;
                }
                return;
            case 5:
                if (i == -1) {
                    ((g70) obj).finishFragment();
                    return;
                }
                return;
            case 6:
                nd0 nd0Var = (nd0) obj;
                if (i == -1) {
                    if (nd0Var.onBackPressed(true)) {
                        nd0Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    nd0Var.c0();
                    return;
                } else {
                    return;
                }
            case 7:
                om0 om0Var = (om0) obj;
                HashSet hashSet = om0Var.y;
                if (i == -1) {
                    if (om0.d0(om0Var).C()) {
                        om0.e0(om0Var).B();
                        hashSet.clear();
                        gl.e0(om0Var.a, new mm0((byte) 0));
                        return;
                    }
                    om0Var.finishFragment();
                    return;
                } else if (i == 2131296496) {
                    HashSet hashSet2 = new HashSet();
                    ArrayList arrayList = new ArrayList();
                    HashSet hashSet3 = new HashSet();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        int intValue = ((Integer) it.next()).intValue();
                        ArrayList arrayList2 = om0Var.e.a;
                        int size = arrayList2.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 < size) {
                                Object obj2 = arrayList2.get(i4);
                                i4++;
                                z77Var = (z77) obj2;
                                if (z77Var == null || z77Var.e1() != intValue) {
                                }
                            } else {
                                z77Var = null;
                            }
                        }
                        cb cbVar = om0Var.f;
                        if (cbVar != null && z77Var == null) {
                            ArrayList arrayList3 = cbVar.a;
                            int size2 = arrayList3.size();
                            int i5 = 0;
                            while (true) {
                                if (i5 < size2) {
                                    Object obj3 = arrayList3.get(i5);
                                    i5++;
                                    z77 z77Var2 = (z77) obj3;
                                    if (z77Var2 != null && z77Var2.e1() == intValue) {
                                        z77Var = z77Var2;
                                    }
                                }
                            }
                        }
                        if (z77Var != null) {
                            arrayList.add(z77Var);
                            hashSet3.add(Integer.valueOf(z77Var.e1()));
                            hashSet2.add(eb.a(z77Var));
                        }
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, om0Var.getResourceProvider(), om0Var.getParentActivity());
                    String G = ue6.G(hashSet3.size(), "DeleteOptionsTitle", new Object[0]);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = G;
                    if (hashSet3.size() == 1) {
                        str = "AreYouSureUnsaveSingleMessage";
                    } else {
                        str = "AreYouSureUnsaveFewMessages";
                    }
                    hdVar.U = ue6.N0(str);
                    alertDialog$Builder.j(ue6.M0(2131751555, null), new o(om0Var, hashSet3, (byte) 18));
                    alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                    alertDialog$Builder.c(-1);
                    alertDialog$Builder.o();
                    return;
                } else if (i == 2131296500) {
                    om0Var.h0();
                    return;
                } else {
                    return;
                }
            case 8:
                if (i == -1) {
                    ((gp0) obj).finishFragment();
                    return;
                }
                return;
            case 9:
                ((cs0) obj).g0(i);
                return;
            case 10:
                if (i == -1) {
                    ((mt0) obj).finishFragment();
                    return;
                }
                return;
            case 11:
                if (i == -1) {
                    ((zy0) obj).dismiss();
                    return;
                }
                return;
            case 12:
                s41 s41Var = (s41) obj;
                if (i == -1) {
                    if (s41Var.onBackPressed(true)) {
                        s41Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    s41Var.k0();
                    return;
                } else {
                    return;
                }
            case 13:
                if (i == -1) {
                    ((p61) obj).finishFragment();
                    return;
                }
                return;
            case 14:
                l71 l71Var = (l71) obj;
                if (i == -1) {
                    if (l71.Z(l71Var).N()) {
                        p71 p71Var = l71Var.e0;
                        if (p71Var != null) {
                            p71Var.d();
                        }
                        x61 x61Var = l71Var.N;
                        if (x61Var != null) {
                            x61Var.f(false);
                            l71Var.N.e();
                            return;
                        }
                        return;
                    }
                    l71Var.finishFragment();
                    return;
                } else if (i == 1) {
                    l71Var.i0();
                    return;
                } else if (i == 3) {
                    l71Var.h0(false);
                    return;
                } else if (i == 4) {
                    l71Var.h0(true);
                    return;
                } else {
                    return;
                }
            case 15:
                x81 x81Var = (x81) obj;
                if (i == -1) {
                    if (x81Var.Q == 0 && x81Var.R == 0 && !x81Var.H) {
                        x81Var.finishFragment();
                        return;
                    }
                    x81Var.H = false;
                    x81Var.Q = 0;
                    x81Var.R = 0;
                    x81Var.C0();
                    x81Var.t0();
                    return;
                }
                return;
            case 16:
                w91 w91Var = (w91) obj;
                if (i == -1) {
                    lqaVar = ((e) w91Var).simpleActionBar;
                    if (lqaVar.N()) {
                        w91Var.e0(true);
                        return;
                    } else {
                        w91Var.finishFragment();
                        return;
                    }
                } else if (i == 2) {
                    w91Var.n0(false);
                    return;
                } else if (i == 3) {
                    w91Var.n0(true);
                    return;
                } else if (i == 4) {
                    w91Var.l0(false);
                    if (w91Var.s) {
                        b0 = p31.Y();
                    } else {
                        b0 = p31.b0(w91Var);
                    }
                    h31 J = b0.J(2131623990, gl.T2(ue6.M0(2131749205, null)), ue6.M0(2131743530, null), 5000, true, new gs0(this, (byte) 16));
                    J.j = 5000;
                    J.j();
                    return;
                } else {
                    return;
                }
            case 17:
                if (i == -1) {
                    ((za1) obj).finishFragment();
                    return;
                }
                return;
            case 18:
                we1 we1Var = (we1) obj;
                if (i == -1) {
                    we1Var.finishFragment();
                    return;
                } else if (i == 1 && we1Var.a.getText().length() != 0) {
                    we1Var.Z();
                    we1Var.finishFragment();
                    return;
                } else {
                    return;
                }
            case 19:
                jf1 jf1Var = (jf1) obj;
                if (i == -1) {
                    jf1Var.finishFragment();
                    return;
                } else if (i == 1) {
                    jf1Var.l0();
                    jf1Var.k0();
                    return;
                } else {
                    return;
                }
            case 20:
                if (i == -1) {
                    ((kg1) obj).finishFragment();
                    return;
                }
                return;
            case 21:
                ki1 ki1Var = (ki1) obj;
                if (i == -1) {
                    if (ki1Var.b >= ki1Var.Z0() && ki1Var.U0()) {
                        ki1Var.c1();
                        return;
                    } else {
                        ki1Var.finishFragment();
                        return;
                    }
                } else if (i == 1) {
                    FrameLayout frameLayout = (FrameLayout) ki1Var.getParentActivity().getWindow().getDecorView();
                    Bitmap createBitmap = Bitmap.createBitmap(frameLayout.getWidth(), frameLayout.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    ki1Var.M.setAlpha(0.0f);
                    frameLayout.draw(canvas);
                    ki1Var.M.setAlpha(1.0f);
                    Paint paint = new Paint(1);
                    paint.setColor(-16777216);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                    Paint paint2 = new Paint(1);
                    paint2.setFilterBitmap(true);
                    int[] iArr = new int[2];
                    ki1Var.M.getLocationInWindow(iArr);
                    float f = iArr[0];
                    float f2 = iArr[1];
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                    uh1 uh1Var = new uh1(ki1Var, ki1Var.getParentActivity(), canvas, (ki1Var.M.getMeasuredWidth() / 2.0f) + f, (ki1Var.M.getMeasuredHeight() / 2.0f) + f2, Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + gl.n, paint, createBitmap, paint2, f, f2, (byte) 0);
                    ki1Var.n0 = uh1Var;
                    uh1Var.setOnTouchListener(new p8((byte) 25));
                    ki1Var.o0 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ki1Var.p0 = ofFloat;
                    ofFloat.addUpdateListener(new vh1(ki1Var, (byte) 0));
                    ki1Var.p0.addListener(new n81(ki1Var, (byte) 6));
                    ki1Var.p0.setDuration(400L);
                    ki1Var.p0.setInterpolator(lu3.e);
                    ki1Var.p0.start();
                    frameLayout.addView(ki1Var.n0, new ViewGroup.LayoutParams(-1, -1));
                    gl.d3(new ph1(ki1Var, (byte) 1));
                    return;
                } else {
                    return;
                }
            case 22:
                ui1 ui1Var = (ui1) obj;
                long j = ui1Var.k0;
                li1 li1Var = ui1Var.x0;
                if (i == -1) {
                    if (ui1Var.t0) {
                        ui1Var.k0();
                        return;
                    } else {
                        ui1Var.finishFragment();
                        return;
                    }
                } else if (i == 1) {
                    int i6 = ui1Var.j0;
                    if (i6 == 0) {
                        if (ui1Var.getParentActivity() != null) {
                            if (ui1Var.t0) {
                                ui1Var.k0();
                                return;
                            } else if (ui1Var.d.a.length() == 0) {
                                Vibrator vibrator = (Vibrator) ui1Var.getParentActivity().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                }
                                gl.A3(ui1Var.d);
                                return;
                            } else {
                                ui1Var.t0 = true;
                                gl.e3(li1Var, 200L);
                                if (!ui1Var.x.g()) {
                                    i3 = ((e) ui1Var).currentAccount;
                                    ui1Var.u0 = Integer.valueOf(fg7.s1(i3).S(ui1Var.d.getText().toString(), new ArrayList(), ui1Var.y.getText().toString(), 2, false, null, null, -1, ui1Var));
                                    return;
                                }
                                ui1Var.s0 = true;
                                return;
                            }
                        }
                        return;
                    } else if (i6 == 1) {
                        if (!ui1Var.c0) {
                            if (ui1Var.y.length() == 0) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ui1Var.getParentActivity());
                                String M0 = ue6.M0(2131752278, null);
                                hd hdVar2 = alertDialog$Builder2.a;
                                hdVar2.S = M0;
                                hdVar2.U = ue6.M0(2131752279, null);
                                alertDialog$Builder2.j(ue6.M0(2131751998, null), null);
                                ui1Var.showDialog(hdVar2);
                                return;
                            } else if (!ui1Var.b0) {
                                Vibrator vibrator2 = (Vibrator) ui1Var.getParentActivity().getSystemService("vibrator");
                                if (vibrator2 != null) {
                                    vibrator2.vibrate(200L);
                                }
                                gl.A3(ui1Var.W);
                                return;
                            } else {
                                gl.e3(li1Var, 200L);
                                i2 = ((e) ui1Var).currentAccount;
                                fg7 s1 = fg7.s1(i2);
                                long j2 = ui1Var.k0;
                                String str2 = ui1Var.Z;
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
                                                ui1 ui1Var2 = (ui1) r8Var.b;
                                                ui1Var2.m0(false);
                                                ohc ohcVar = ui1Var2.v0;
                                                if (ohcVar != null) {
                                                    ohcVar.a(ui1Var2, Long.valueOf(ui1Var2.k0));
                                                    return;
                                                }
                                                return;
                                            default:
                                                ui1 ui1Var3 = (ui1) r8Var.b;
                                                ui1Var3.m0(false);
                                                ohc ohcVar2 = ui1Var3.v0;
                                                if (ohcVar2 != null) {
                                                    ohcVar2.a(ui1Var3, Long.valueOf(ui1Var3.k0));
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
                                                ui1 ui1Var2 = (ui1) r8Var.b;
                                                ui1Var2.m0(false);
                                                ohc ohcVar = ui1Var2.v0;
                                                if (ohcVar != null) {
                                                    ohcVar.a(ui1Var2, Long.valueOf(ui1Var2.k0));
                                                    return;
                                                }
                                                return;
                                            default:
                                                ui1 ui1Var3 = (ui1) r8Var.b;
                                                ui1Var3.m0(false);
                                                ohc ohcVar2 = ui1Var3.v0;
                                                if (ohcVar2 != null) {
                                                    ohcVar2.a(ui1Var3, Long.valueOf(ui1Var3.k0));
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                };
                                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                                tL_channels_updateUsername.channel = s1.h1(j2);
                                tL_channels_updateUsername.username = str2;
                                s1.getConnectionsManager().sendRequest(tL_channels_updateUsername, new fd7(s1, j2, str2, runnable, ui1Var, tL_channels_updateUsername, runnable2), 64);
                            }
                        } else {
                            ohc ohcVar = ui1Var.v0;
                            if (ohcVar != null) {
                                ohcVar.a(ui1Var, Long.valueOf(j));
                            }
                        }
                        if (ui1Var.v0 == null) {
                            Bundle bundle = new Bundle();
                            bundle.putInt("step", 2);
                            bundle.putLong("chatId", j);
                            bundle.putInt("chatType", 2);
                            ui1Var.presentFragment(new rf5(bundle), true);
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
                u92 u92Var = (u92) obj;
                if (i == -1 && !u92Var.d0(true)) {
                    u92Var.finishFragment();
                    return;
                }
                return;
            case 24:
                ha2 ha2Var = (ha2) obj;
                if (i == -1) {
                    if (ha2Var.c0(true)) {
                        ha2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    ha2Var.o0();
                    return;
                } else {
                    return;
                }
            case 25:
                if (i == -1) {
                    ((pb2) obj).finishFragment();
                    return;
                }
                return;
            case 26:
                if (i == -1) {
                    ((he2) obj).finishFragment();
                    return;
                }
                return;
            case 27:
                te2 te2Var = (te2) obj;
                if (i == -1) {
                    if (te2Var.c0(true)) {
                        te2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    te2Var.o0(true);
                    return;
                } else {
                    return;
                }
            case 28:
                eh2 eh2Var = (eh2) obj;
                if (i == -1) {
                    if (eh2Var.h0(true)) {
                        eh2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    eh2Var.y0();
                    return;
                } else {
                    return;
                }
            default:
                oh2 oh2Var = (oh2) obj;
                if (i == -1) {
                    if (oh2Var.onBackPressed(true)) {
                        oh2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    oh2Var.f0();
                    return;
                } else {
                    return;
                }
        }
    }
}
