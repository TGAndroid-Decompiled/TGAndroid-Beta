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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class lu8 extends t99 {
    public final Context c;
    public final HashMap d = new HashMap();
    public final ProfileActivity e;

    public lu8(ProfileActivity profileActivity, Context context) {
        this.e = profileActivity;
        this.c = context;
    }

    @Override
    public final void A(xa9 xa9Var) {
        int b = xa9Var.b();
        ProfileActivity profileActivity = this.e;
        if (b == profileActivity.P2) {
            profileActivity.N2 = null;
        }
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        ProfileActivity profileActivity = this.e;
        if (profileActivity.g3 != -1) {
            int b = xa9Var.b();
            if (b != profileActivity.g3 && b != profileActivity.U2 && b != profileActivity.i3 && b != profileActivity.h3 && b != profileActivity.W2 && b != profileActivity.X2 && b != profileActivity.A3 && b != profileActivity.j3 && b != profileActivity.k3 && b != profileActivity.r3 && b != profileActivity.o3 && b != profileActivity.l3 && b != profileActivity.n3 && b != profileActivity.s3 && b != profileActivity.t3 && b != profileActivity.w3 && b != profileActivity.x3 && b != profileActivity.y3 && b != profileActivity.z3 && b != profileActivity.P2 && b != profileActivity.d4 && b != profileActivity.f4 && b != profileActivity.j4 && b != profileActivity.i4 && b != profileActivity.m3 && b != profileActivity.V2 && b != profileActivity.R2 && b != profileActivity.g4 && b != profileActivity.h4 && b != profileActivity.t4) {
                return false;
            }
        } else {
            View view = xa9Var.a;
            if (view instanceof xdc) {
                Object currentObject = ((xdc) view).getCurrentObject();
                if ((currentObject instanceof TLRPC.User) && nec.D((TLRPC.User) currentObject)) {
                    return false;
                }
            }
            int i = xa9Var.f;
            if (i == 1 || i == 5 || i == 7 || i == 11 || i == 31 || i == 28 || i == 12 || i == 13 || i == 9 || i == 10 || i == 25 || i == 34 || i == 32) {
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
                    SpannableString spannableString = new SpannableString(b10.i("@", tL_username.username));
                    HashMap hashMap = this.d;
                    ClickableSpan clickableSpan = (ClickableSpan) hashMap.get(tL_username);
                    if (clickableSpan == null) {
                        du8 du8Var = new du8(this, tL_username, tL_username.username);
                        hashMap.put(tL_username, du8Var);
                        clickableSpan = du8Var;
                    }
                    spannableString.setSpan(clickableSpan, 0, spannableString.length(), 33);
                    spannableString.setSpan(new kp4(brb.Xc, this.e.A0), 0, spannableString.length(), 33);
                    spannableStringBuilder.append((CharSequence) spannableString);
                    if (i2 < arrayList2.size() - 1) {
                        spannableStringBuilder.append((CharSequence) ", ");
                    }
                }
                String M0 = nd6.M0(2131743291, null);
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

    @Override
    public final int b() {
        return this.e.O2;
    }

    @Override
    public final int d(int i) {
        int i2;
        int i3;
        int i4;
        ProfileActivity profileActivity = this.e;
        if (i != profileActivity.E3 && i != profileActivity.B4 && i != profileActivity.f3 && i != profileActivity.T2 && i != profileActivity.q3 && i != profileActivity.v3 && i != profileActivity.v4) {
            if (i != profileActivity.H3 && i != profileActivity.J3 && i != profileActivity.U2 && i != profileActivity.V2) {
                if (i != profileActivity.M3 && i != profileActivity.W2) {
                    if (i == profileActivity.I3) {
                        return 30;
                    }
                    if (i != profileActivity.K3 && i != profileActivity.L3 && i != profileActivity.X2) {
                        if (i != profileActivity.y4 && i != profileActivity.z4 && i != profileActivity.W3 && i != profileActivity.Y3 && i != profileActivity.X3 && i != profileActivity.F4 && i != profileActivity.G4 && i != profileActivity.H4 && i != profileActivity.I4 && i != profileActivity.O4 && i != profileActivity.E4 && i != profileActivity.U4 && i != profileActivity.T4 && i != profileActivity.V3 && i != profileActivity.g3 && i != profileActivity.i3 && i != profileActivity.h3 && i != profileActivity.j3 && i != profileActivity.k3 && i != profileActivity.r3 && i != profileActivity.o3 && i != profileActivity.l3 && i != profileActivity.n3 && i != profileActivity.s3 && i != profileActivity.t3 && i != profileActivity.w3 && i != profileActivity.x3 && i != profileActivity.y3 && i != profileActivity.z3 && i != profileActivity.P2 && i != profileActivity.d4 && i != profileActivity.b4 && i != profileActivity.a4 && i != profileActivity.m3 && i != profileActivity.j4 && i != profileActivity.i4 && i != profileActivity.J4 && i != profileActivity.K4 && i != profileActivity.L4) {
                            i2 = profileActivity.botPermissionLocation;
                            if (i != i2) {
                                i3 = profileActivity.botPermissionBiometry;
                                if (i != i3) {
                                    i4 = profileActivity.botPermissionEmojiStatus;
                                    if (i != i4 && i != profileActivity.h4) {
                                        if (i == profileActivity.N3) {
                                            return 5;
                                        }
                                        if (i == profileActivity.O3) {
                                            return 6;
                                        }
                                        if (i == profileActivity.R3) {
                                            return 20;
                                        }
                                        if (i != profileActivity.V4 && i != profileActivity.P4 && i != profileActivity.u4 && i != profileActivity.A4 && i != profileActivity.e3 && i != profileActivity.p3 && i != profileActivity.u3 && i != profileActivity.Q2 && i != profileActivity.c3 && i != profileActivity.Y2 && i != profileActivity.k4 && i != profileActivity.Z3 && i != profileActivity.c4 && i != profileActivity.S2 && i != profileActivity.a3 && i != profileActivity.N4 && i != profileActivity.x4 && i != profileActivity.M4 && i != profileActivity.s4) {
                                            if (i >= profileActivity.C4 && i < profileActivity.D4) {
                                                return 8;
                                            }
                                            if (i == profileActivity.B3) {
                                                return 11;
                                            }
                                            if (i == profileActivity.C3) {
                                                return 31;
                                            }
                                            if (i == profileActivity.D3) {
                                                return 12;
                                            }
                                            if (i == profileActivity.S4) {
                                                return 13;
                                            }
                                            if (i == profileActivity.A3) {
                                                return 14;
                                            }
                                            if (i != profileActivity.d3 && i != profileActivity.b3 && i != profileActivity.Z2) {
                                                if (i == profileActivity.e4) {
                                                    return 17;
                                                }
                                                if (i == profileActivity.f4) {
                                                    return 18;
                                                }
                                                if (i == profileActivity.g4) {
                                                    return 24;
                                                }
                                                if (i == profileActivity.Q3) {
                                                    return 21;
                                                }
                                                if (i == profileActivity.P3) {
                                                    return 22;
                                                }
                                                if (i == profileActivity.R2) {
                                                    return 23;
                                                }
                                                if (i == profileActivity.l4) {
                                                    return 25;
                                                }
                                                if (i == profileActivity.m4) {
                                                    return 34;
                                                }
                                                if (i >= profileActivity.n4 && i < profileActivity.o4) {
                                                    return 35;
                                                }
                                                if (i != profileActivity.p4) {
                                                    if (i != profileActivity.S3 && i != profileActivity.U3 && i != profileActivity.q4) {
                                                        if (i == profileActivity.r4) {
                                                            return 32;
                                                        }
                                                        if (i == profileActivity.t4) {
                                                            return 33;
                                                        }
                                                        if (i == profileActivity.T3) {
                                                            return 27;
                                                        }
                                                        if (i != profileActivity.F3 && i != profileActivity.G3) {
                                                            return 0;
                                                        }
                                                        return 28;
                                                    }
                                                    return 26;
                                                }
                                                return 4;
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
    public final void t(defpackage.xa9 r28, int r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lu8.t(xa9, int):void");
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        job fh5Var;
        boolean z;
        boolean z2;
        dob dobVar;
        int i2;
        float f;
        View hu8Var;
        fu8 fu8Var;
        int i3;
        int i4 = 1;
        Context context = this.c;
        ProfileActivity profileActivity = this.e;
        switch (i) {
            case 1:
                fh5Var = new fh5(this.c, brb.L6, 18, 7, false, profileActivity.A0);
                break;
            case 2:
            case 19:
            case 30:
                wqb wqbVar = profileActivity.A0;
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
                dob dobVar2 = new dob(18, wqbVar, this.c, z, z2);
                dobVar2.setContentDescriptionValueFirst(true);
                dobVar = dobVar2;
                fh5Var = dobVar;
                break;
            case 3:
                fu8 fu8Var2 = new fu8(this, context, profileActivity, profileActivity.A0);
                profileActivity.o6 = fu8Var2;
                fu8Var = fu8Var2;
                fh5Var = fu8Var;
                break;
            case 4:
                fu8Var = new ha2(this, context, profileActivity.A0);
                fh5Var = fu8Var;
                break;
            case 5:
                View oq3Var = new oq3(context, profileActivity.A0);
                oq3Var.setPadding(hm.L(20.0f), hm.L(4.0f), 0, 0);
                fh5Var = oq3Var;
                break;
            case 6:
                fh5Var = new zq7(context, 18, 70, false, profileActivity.A0);
                break;
            case 7:
                fh5Var = new kfa(context, (mk9) null);
                break;
            case 8:
                if (profileActivity.E4 == -1) {
                    i2 = 9;
                } else {
                    i2 = 6;
                }
                dobVar = new xdc(i2, 0, profileActivity.A0, this.c, true, false);
                fh5Var = dobVar;
                break;
            case 9:
            case 10:
            case 14:
            case 16:
            case 29:
            default:
                job jobVar = new job(10, profileActivity.A0, context);
                jobVar.getTextView().setGravity(1);
                asb.X(jobVar.getTextView(), brb.A6, profileActivity.A0);
                jobVar.getTextView().setMovementMethod(null);
                jobVar.setText(hm.C0());
                jobVar.getTextView().setPadding(0, hm.L(14.0f), 0, hm.L(14.0f));
                fh5Var = jobVar;
                break;
            case 11:
            case 31:
                if (i == 31) {
                    f = 12.0f;
                } else {
                    f = 6.0f;
                }
                hu8Var = new hu8(context, hm.L(f));
                hu8Var.setTag(-33024);
                fh5Var = hu8Var;
                break;
            case 12:
                hu8Var = new iu8(this, context);
                hu8Var.setBackground(new ColorDrawable(0));
                hu8Var.setTag(-33024);
                fh5Var = hu8Var;
                break;
            case 13:
                if (profileActivity.O.getParent() != null) {
                    ((ViewGroup) profileActivity.O.getParent()).removeView(profileActivity.O);
                }
                View view = profileActivity.O;
                view.setTag(-33024);
                fh5Var = view;
                break;
            case 15:
                fu8Var = new ku8(this, context, profileActivity.A0);
                fh5Var = fu8Var;
                break;
            case 17:
                fh5Var = new job(context, profileActivity.A0);
                break;
            case 18:
            case 24:
                if (i == 18) {
                    i4 = 0;
                }
                View qx8Var = new qx8(i4, profileActivity.A0, context);
                asb.h(brb.d6, profileActivity.A0, qx8Var);
                fh5Var = qx8Var;
                break;
            case 20:
                fh5Var = new xnb(18, profileActivity.A0, context, false);
                break;
            case 21:
                View gx8Var = new gx8(context, profileActivity.A0);
                asb.h(brb.d6, profileActivity.A0, gx8Var);
                fh5Var = gx8Var;
                break;
            case 22:
                View bx8Var = new bx8(context, profileActivity.A0);
                asb.h(brb.d6, profileActivity.A0, bx8Var);
                fh5Var = bx8Var;
                break;
            case 23:
                fh5Var = new jv8(profileActivity);
                break;
            case 25:
                FrameLayout frameLayout = new FrameLayout(context);
                c61 c61Var = new c61(profileActivity.A0, context, true);
                c61Var.f();
                c61Var.i(nd6.M0(2131746403, null), false, true);
                c61Var.setOnClickListener(new zt8(this, (byte) 1));
                frameLayout.addView(c61Var, dve.d(-1, 48.0f, 119, 18.0f, 14.0f, 18.0f, 14.0f));
                asb.h(brb.d6, profileActivity.A0, frameLayout);
                fu8Var = frameLayout;
                fh5Var = fu8Var;
                break;
            case 26:
                fh5Var = new job(context, profileActivity.A0);
                break;
            case 27:
                fh5Var = new zb(context, profileActivity.A0);
                break;
            case 28:
                View w72Var = new w72(context, (byte) 21);
                w72Var.setTag(-33024);
                fh5Var = w72Var;
                break;
            case 32:
                fh5Var = new wu8(profileActivity, context);
                break;
            case 33:
                fh5Var = new gp2(context, profileActivity.A0);
                break;
            case 34:
                FrameLayout frameLayout2 = new FrameLayout(context);
                c61 c61Var2 = new c61(profileActivity.A0, context, true);
                c61Var2.f();
                c61Var2.i(nd6.M0(2131754298, null), false, true);
                c61Var2.setOnClickListener(new zt8(this, (byte) 0));
                frameLayout2.addView(c61Var2, dve.d(-1, 48.0f, 119, 18.0f, 10.0f, 18.0f, 10.0f));
                frameLayout2.setBackgroundColor(brb.v0(brb.d6, profileActivity.A0));
                fu8Var = frameLayout2;
                fh5Var = fu8Var;
                break;
            case 35:
                i3 = ((e) profileActivity).currentAccount;
                fh5Var = new dd(i3, profileActivity.A0, context);
                break;
        }
        if (i != 13) {
            fh5Var.setLayoutParams(new ja9(-1, -2));
        }
        return new xa9(fh5Var);
    }

    @Override
    public final void y(xa9 xa9Var) {
        View view = xa9Var.a;
        ProfileActivity profileActivity = this.e;
        if (view == profileActivity.O) {
            profileActivity.Q = true;
        }
        if (view instanceof dob) {
            ((dob) view).a.setLoading(profileActivity.t5);
            ((dob) view).b.setLoading(profileActivity.t5);
        }
    }

    @Override
    public final void z(xa9 xa9Var) {
        View view = xa9Var.a;
        ProfileActivity profileActivity = this.e;
        if (view == profileActivity.O) {
            profileActivity.Q = false;
        }
    }
}
