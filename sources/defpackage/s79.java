package defpackage;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class s79 extends an9 {
    public final e79 c;
    public final Context d;
    public final HashMap e = new HashMap();
    public final ProfileActivity f;

    public s79(ProfileActivity profileActivity, Context context) {
        this.f = profileActivity;
        this.c = profileActivity.R5;
        this.d = context;
    }

    @Override
    public final void A(co9 co9Var) {
        int b = co9Var.b();
        ProfileActivity profileActivity = this.f;
        if (b == profileActivity.S2) {
            profileActivity.Q2 = null;
        }
    }

    @Override
    public final boolean D(co9 co9Var) {
        ProfileActivity profileActivity = this.f;
        if (profileActivity.j3 != -1) {
            int b = co9Var.b();
            if (b != profileActivity.j3 && b != profileActivity.X2 && b != profileActivity.l3 && b != profileActivity.k3 && b != profileActivity.Z2 && b != profileActivity.a3 && b != profileActivity.D3 && b != profileActivity.m3 && b != profileActivity.n3 && b != profileActivity.u3 && b != profileActivity.r3 && b != profileActivity.o3 && b != profileActivity.q3 && b != profileActivity.v3 && b != profileActivity.w3 && b != profileActivity.z3 && b != profileActivity.A3 && b != profileActivity.B3 && b != profileActivity.C3 && b != profileActivity.S2 && b != profileActivity.g4 && b != profileActivity.i4 && b != profileActivity.m4 && b != profileActivity.l4 && b != profileActivity.p3 && b != profileActivity.Y2 && b != profileActivity.U2 && b != profileActivity.j4 && b != profileActivity.k4 && b != profileActivity.r4) {
                return false;
            }
        } else {
            View view = co9Var.a;
            if (view instanceof wtc) {
                Object currentObject = ((wtc) view).getCurrentObject();
                if ((currentObject instanceof TLRPC.User) && muc.D((TLRPC.User) currentObject)) {
                    return false;
                }
            }
            int i = co9Var.f;
            if (i == 1 || i == 5 || i == 7 || i == 11 || i == 31 || i == 28 || i == 12 || i == 13 || i == 9 || i == 10 || i == 25 || i == 32) {
                return false;
            }
        }
        return true;
    }

    public final CharSequence E(String str, ArrayList arrayList, String str2) {
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            int i = 0;
            while (i < arrayList2.size()) {
                if (!((TLRPC.TL_username) arrayList2.get(i)).active || (str != null && str.equals(((TLRPC.TL_username) arrayList2.get(i)).username))) {
                    arrayList2.remove(i);
                    i--;
                }
                i++;
            }
            if (arrayList2.size() > 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    TLRPC.TL_username tL_username = (TLRPC.TL_username) arrayList2.get(i2);
                    SpannableString spannableString = new SpannableString(y40.i("@", tL_username.username));
                    HashMap hashMap = this.e;
                    ClickableSpan clickableSpan = (ClickableSpan) hashMap.get(tL_username);
                    if (clickableSpan == null) {
                        k79 k79Var = new k79(this, tL_username, tL_username.username);
                        hashMap.put(tL_username, k79Var);
                        clickableSpan = k79Var;
                    }
                    spannableString.setSpan(clickableSpan, 0, spannableString.length(), 33);
                    spannableString.setSpan(new bw4(j6c.Rc, this.c), 0, spannableString.length(), 33);
                    spannableStringBuilder.append((CharSequence) spannableString);
                    if (i2 < arrayList2.size() - 1) {
                        spannableStringBuilder.append((CharSequence) ", ");
                    }
                }
                String M0 = on6.M0(2131743190, null);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(M0);
                int indexOf = M0.indexOf("%1$s");
                if (indexOf >= 0) {
                    spannableStringBuilder2.replace(indexOf, indexOf + 4, (CharSequence) spannableStringBuilder);
                }
                return spannableStringBuilder2;
            }
        }
        return str2;
    }

    public final int F(int i) {
        return j6c.u0(i, this.f.R5);
    }

    @Override
    public final int b() {
        return this.f.R2;
    }

    @Override
    public final int d(int i) {
        int i2;
        int i3;
        int i4;
        ProfileActivity profileActivity = this.f;
        if (i != profileActivity.H3 && i != profileActivity.z4 && i != profileActivity.i3 && i != profileActivity.W2 && i != profileActivity.t3 && i != profileActivity.y3 && i != profileActivity.t4) {
            if (i != profileActivity.K3 && i != profileActivity.M3 && i != profileActivity.X2 && i != profileActivity.Y2) {
                if (i != profileActivity.P3 && i != profileActivity.Z2) {
                    if (i == profileActivity.L3) {
                        return 30;
                    }
                    if (i != profileActivity.N3 && i != profileActivity.O3 && i != profileActivity.a3) {
                        if (i != profileActivity.w4 && i != profileActivity.x4 && i != profileActivity.Z3 && i != profileActivity.b4 && i != profileActivity.a4 && i != profileActivity.D4 && i != profileActivity.E4 && i != profileActivity.F4 && i != profileActivity.G4 && i != profileActivity.M4 && i != profileActivity.C4 && i != profileActivity.S4 && i != profileActivity.R4 && i != profileActivity.Y3 && i != profileActivity.j3 && i != profileActivity.l3 && i != profileActivity.k3 && i != profileActivity.m3 && i != profileActivity.n3 && i != profileActivity.u3 && i != profileActivity.r3 && i != profileActivity.o3 && i != profileActivity.q3 && i != profileActivity.v3 && i != profileActivity.w3 && i != profileActivity.z3 && i != profileActivity.A3 && i != profileActivity.B3 && i != profileActivity.C3 && i != profileActivity.S2 && i != profileActivity.g4 && i != profileActivity.e4 && i != profileActivity.d4 && i != profileActivity.p3 && i != profileActivity.m4 && i != profileActivity.l4 && i != profileActivity.H4 && i != profileActivity.I4 && i != profileActivity.J4) {
                            i2 = profileActivity.botPermissionLocation;
                            if (i != i2) {
                                i3 = profileActivity.botPermissionBiometry;
                                if (i != i3) {
                                    i4 = profileActivity.botPermissionEmojiStatus;
                                    if (i != i4 && i != profileActivity.k4) {
                                        if (i == profileActivity.Q3) {
                                            return 5;
                                        }
                                        if (i == profileActivity.R3) {
                                            return 6;
                                        }
                                        if (i == profileActivity.U3) {
                                            return 20;
                                        }
                                        if (i != profileActivity.T4 && i != profileActivity.N4 && i != profileActivity.s4 && i != profileActivity.y4 && i != profileActivity.h3 && i != profileActivity.s3 && i != profileActivity.x3 && i != profileActivity.T2 && i != profileActivity.f3 && i != profileActivity.b3 && i != profileActivity.n4 && i != profileActivity.c4 && i != profileActivity.f4 && i != profileActivity.V2 && i != profileActivity.d3 && i != profileActivity.L4 && i != profileActivity.v4 && i != profileActivity.K4 && i != profileActivity.q4) {
                                            if (i >= profileActivity.A4 && i < profileActivity.B4) {
                                                return 8;
                                            }
                                            if (i == profileActivity.E3) {
                                                return 11;
                                            }
                                            if (i == profileActivity.F3) {
                                                return 31;
                                            }
                                            if (i == profileActivity.G3) {
                                                return 12;
                                            }
                                            if (i == profileActivity.Q4) {
                                                return 13;
                                            }
                                            if (i == profileActivity.D3) {
                                                return 14;
                                            }
                                            if (i != profileActivity.g3 && i != profileActivity.e3 && i != profileActivity.c3) {
                                                if (i == profileActivity.h4) {
                                                    return 17;
                                                }
                                                if (i == profileActivity.i4) {
                                                    return 18;
                                                }
                                                if (i == profileActivity.j4) {
                                                    return 24;
                                                }
                                                if (i == profileActivity.T3) {
                                                    return 21;
                                                }
                                                if (i == profileActivity.S3) {
                                                    return 22;
                                                }
                                                if (i == profileActivity.U2) {
                                                    return 23;
                                                }
                                                if (i == profileActivity.o4) {
                                                    return 25;
                                                }
                                                if (i != profileActivity.V3 && i != profileActivity.X3) {
                                                    if (i == profileActivity.p4) {
                                                        return 32;
                                                    }
                                                    if (i == profileActivity.r4) {
                                                        return 33;
                                                    }
                                                    if (i == profileActivity.W3) {
                                                        return 27;
                                                    }
                                                    if (i != profileActivity.I3 && i != profileActivity.J3) {
                                                        return 0;
                                                    }
                                                    return 28;
                                                }
                                                return 26;
                                            }
                                            return 15;
                                        }
                                        return 7;
                                    }
                                    return 4;
                                }
                                return 4;
                            }
                            return 4;
                        }
                        return 4;
                    }
                    return 3;
                }
                return 19;
            }
            return 2;
        }
        return 1;
    }

    @Override
    public final void t(defpackage.co9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s79.t(co9, int):void");
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        boolean z;
        boolean z2;
        r3c g38Var;
        l3c l3cVar;
        int i2;
        float f;
        View o79Var;
        m79 m79Var;
        int i3 = 1;
        ProfileActivity profileActivity = this.f;
        Context context = this.d;
        e79 e79Var = this.c;
        switch (i) {
            case 1:
                l3cVar = new qq5(this.d, j6c.F6, 18, 7, false, e79Var);
                g38Var = l3cVar;
                break;
            case 2:
            case 19:
            case 30:
                if (i == 30) {
                    z = true;
                } else {
                    z = false;
                }
                if (i == 19) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                l3c l3cVar2 = new l3c(18, e79Var, this.d, z, z2);
                l3cVar2.setContentDescriptionValueFirst(true);
                l3cVar = l3cVar2;
                g38Var = l3cVar;
                break;
            case 3:
                m79 m79Var2 = new m79(this, context, profileActivity, e79Var);
                profileActivity.E6 = m79Var2;
                m79Var = m79Var2;
                g38Var = m79Var;
                break;
            case 4:
                m79Var = new fc2(this, context, e79Var);
                g38Var = m79Var;
                break;
            case 5:
                View wu3Var = new wu3(context, e79Var);
                wu3Var.setPadding(cm.M(20.0f), cm.M(4.0f), 0, 0);
                g38Var = wu3Var;
                break;
            case 6:
                g38Var = new g38(context, 18, 70, false, e79Var);
                break;
            case 7:
                g38Var = new aua(context, (le9) null);
                break;
            case 8:
                if (profileActivity.C4 == -1) {
                    i2 = 9;
                } else {
                    i2 = 6;
                }
                l3cVar = new wtc(i2, 0, e79Var, this.d, true, false);
                g38Var = l3cVar;
                break;
            case 9:
            case 10:
            case 14:
            case 16:
            case 29:
            default:
                r3c r3cVar = new r3c(10, e79Var, context);
                r3cVar.getTextView().setGravity(1);
                m7c.X(r3cVar.getTextView(), j6c.u6, e79Var);
                r3cVar.getTextView().setMovementMethod(null);
                r3cVar.setText(cm.D0());
                r3cVar.getTextView().setPadding(0, cm.M(14.0f), 0, cm.M(14.0f));
                g38Var = r3cVar;
                break;
            case 11:
            case 31:
                if (i == 31) {
                    f = 12.0f;
                } else {
                    f = 6.0f;
                }
                o79Var = new o79(context, cm.M(f));
                o79Var.setTag(-33024);
                g38Var = o79Var;
                break;
            case 12:
                o79Var = new p79(this, context);
                o79Var.setBackground(new ColorDrawable(0));
                o79Var.setTag(-33024);
                g38Var = o79Var;
                break;
            case 13:
                if (profileActivity.R.getParent() != null) {
                    ((ViewGroup) profileActivity.R.getParent()).removeView(profileActivity.R);
                }
                View view = profileActivity.R;
                view.setTag(-33024);
                g38Var = view;
                break;
            case 15:
                m79Var = new r79(this, context, e79Var);
                g38Var = m79Var;
                break;
            case 17:
                g38Var = new r3c(context, e79Var);
                break;
            case 18:
            case 24:
                if (i == 18) {
                    i3 = 0;
                }
                g38Var = new ab9(context, i3, e79Var);
                break;
            case 20:
                g38Var = new f3c(18, e79Var, context, false);
                break;
            case 21:
                g38Var = new qa9(context, e79Var);
                break;
            case 22:
                g38Var = new la9(context, e79Var);
                break;
            case 23:
                g38Var = new u89(profileActivity, e79Var);
                break;
            case 25:
                FrameLayout frameLayout = new FrameLayout(context);
                f71 f71Var = new f71(e79Var, context, true);
                f71Var.f();
                f71Var.i(on6.M0(2131746314, null), false, true);
                f71Var.setOnClickListener(new g79(this, (byte) 0));
                frameLayout.addView(f71Var, zdf.d(-1, 48.0f, 119, 18.0f, 14.0f, 18.0f, 14.0f));
                m79Var = frameLayout;
                g38Var = m79Var;
                break;
            case 26:
                g38Var = new r3c(context, e79Var);
                break;
            case 27:
                g38Var = new cc(context, e79Var);
                break;
            case 28:
                View q92Var = new q92(context, (byte) 21);
                q92Var.setTag(-33024);
                g38Var = q92Var;
                break;
            case 32:
                g38Var = new g89(profileActivity, context);
                break;
            case 33:
                g38Var = new qr2(context, e79Var);
                break;
        }
        if (i != 13) {
            g38Var.setLayoutParams(new on9(-1, -2));
        }
        return new co9(g38Var);
    }

    @Override
    public final void y(co9 co9Var) {
        View view = co9Var.a;
        ProfileActivity profileActivity = this.f;
        if (view == profileActivity.R) {
            profileActivity.T = true;
        }
        if (view instanceof l3c) {
            ((l3c) view).a.setLoading(profileActivity.r5);
            ((l3c) view).b.setLoading(profileActivity.r5);
        }
    }

    @Override
    public final void z(co9 co9Var) {
        View view = co9Var.a;
        ProfileActivity profileActivity = this.f;
        if (view == profileActivity.R) {
            profileActivity.T = false;
        }
    }
}
