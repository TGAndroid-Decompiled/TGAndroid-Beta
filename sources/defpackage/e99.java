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
public final class e99 extends to9 {
    public final Context c;
    public final HashMap d = new HashMap();
    public final ProfileActivity e;

    public e99(ProfileActivity profileActivity, Context context) {
        this.e = profileActivity;
        this.c = context;
    }

    @Override
    public final void A(vp9 vp9Var) {
        int b = vp9Var.b();
        ProfileActivity profileActivity = this.e;
        if (b == profileActivity.S2) {
            profileActivity.Q2 = null;
        }
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        ProfileActivity profileActivity = this.e;
        if (profileActivity.j3 != -1) {
            int b = vp9Var.b();
            if (b != profileActivity.j3 && b != profileActivity.X2 && b != profileActivity.l3 && b != profileActivity.k3 && b != profileActivity.Z2 && b != profileActivity.a3 && b != profileActivity.D3 && b != profileActivity.m3 && b != profileActivity.n3 && b != profileActivity.u3 && b != profileActivity.r3 && b != profileActivity.o3 && b != profileActivity.q3 && b != profileActivity.v3 && b != profileActivity.w3 && b != profileActivity.z3 && b != profileActivity.A3 && b != profileActivity.B3 && b != profileActivity.C3 && b != profileActivity.S2 && b != profileActivity.g4 && b != profileActivity.i4 && b != profileActivity.m4 && b != profileActivity.l4 && b != profileActivity.p3 && b != profileActivity.Y2 && b != profileActivity.U2 && b != profileActivity.j4 && b != profileActivity.k4 && b != profileActivity.w4) {
                return false;
            }
        } else {
            View view = vp9Var.a;
            if (view instanceof ewc) {
                Object currentObject = ((ewc) view).getCurrentObject();
                if ((currentObject instanceof TLRPC.User) && uwc.D((TLRPC.User) currentObject)) {
                    return false;
                }
            }
            int i = vp9Var.f;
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
                    SpannableString spannableString = new SpannableString(y50.i("@", tL_username.username));
                    HashMap hashMap = this.d;
                    ClickableSpan clickableSpan = (ClickableSpan) hashMap.get(tL_username);
                    if (clickableSpan == null) {
                        w89 w89Var = new w89(this, tL_username, tL_username.username);
                        hashMap.put(tL_username, w89Var);
                        clickableSpan = w89Var;
                    }
                    spannableString.setSpan(clickableSpan, 0, spannableString.length(), 33);
                    spannableString.setSpan(new fx4(l8c.Rc, this.e.D0), 0, spannableString.length(), 33);
                    spannableStringBuilder.append((CharSequence) spannableString);
                    if (i2 < arrayList2.size() - 1) {
                        spannableStringBuilder.append((CharSequence) ", ");
                    }
                }
                String M0 = xo6.M0(2131743114, null);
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
        return this.e.R2;
    }

    @Override
    public final int d(int i) {
        int i2;
        int i3;
        int i4;
        ProfileActivity profileActivity = this.e;
        if (i != profileActivity.H3 && i != profileActivity.E4 && i != profileActivity.i3 && i != profileActivity.W2 && i != profileActivity.t3 && i != profileActivity.y3 && i != profileActivity.y4) {
            if (i != profileActivity.K3 && i != profileActivity.M3 && i != profileActivity.X2 && i != profileActivity.Y2) {
                if (i != profileActivity.P3 && i != profileActivity.Z2) {
                    if (i == profileActivity.L3) {
                        return 30;
                    }
                    if (i != profileActivity.N3 && i != profileActivity.O3 && i != profileActivity.a3) {
                        if (i != profileActivity.B4 && i != profileActivity.C4 && i != profileActivity.Z3 && i != profileActivity.b4 && i != profileActivity.a4 && i != profileActivity.I4 && i != profileActivity.J4 && i != profileActivity.K4 && i != profileActivity.L4 && i != profileActivity.R4 && i != profileActivity.H4 && i != profileActivity.X4 && i != profileActivity.W4 && i != profileActivity.Y3 && i != profileActivity.j3 && i != profileActivity.l3 && i != profileActivity.k3 && i != profileActivity.m3 && i != profileActivity.n3 && i != profileActivity.u3 && i != profileActivity.r3 && i != profileActivity.o3 && i != profileActivity.q3 && i != profileActivity.v3 && i != profileActivity.w3 && i != profileActivity.z3 && i != profileActivity.A3 && i != profileActivity.B3 && i != profileActivity.C3 && i != profileActivity.S2 && i != profileActivity.g4 && i != profileActivity.e4 && i != profileActivity.d4 && i != profileActivity.p3 && i != profileActivity.m4 && i != profileActivity.l4 && i != profileActivity.M4 && i != profileActivity.N4 && i != profileActivity.O4) {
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
                                        if (i != profileActivity.Y4 && i != profileActivity.S4 && i != profileActivity.x4 && i != profileActivity.D4 && i != profileActivity.h3 && i != profileActivity.s3 && i != profileActivity.x3 && i != profileActivity.T2 && i != profileActivity.f3 && i != profileActivity.b3 && i != profileActivity.n4 && i != profileActivity.c4 && i != profileActivity.f4 && i != profileActivity.V2 && i != profileActivity.d3 && i != profileActivity.Q4 && i != profileActivity.A4 && i != profileActivity.P4 && i != profileActivity.v4) {
                                            if (i >= profileActivity.F4 && i < profileActivity.G4) {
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
                                            if (i == profileActivity.V4) {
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
                                                if (i == profileActivity.p4) {
                                                    return 34;
                                                }
                                                if (i >= profileActivity.q4 && i < profileActivity.r4) {
                                                    return 35;
                                                }
                                                if (i != profileActivity.s4) {
                                                    if (i != profileActivity.V3 && i != profileActivity.X3 && i != profileActivity.t4) {
                                                        if (i == profileActivity.u4) {
                                                            return 32;
                                                        }
                                                        if (i == profileActivity.w4) {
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
    public final void t(defpackage.vp9 r28, int r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e99.t(vp9, int):void");
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        m5c xr5Var;
        boolean z;
        boolean z2;
        int i2;
        float f;
        View a99Var;
        y89 y89Var;
        int i3;
        int i4 = 1;
        Context context = this.c;
        ProfileActivity profileActivity = this.e;
        switch (i) {
            case 1:
                xr5Var = new xr5(this.c, l8c.F6, 18, 7, false, profileActivity.D0);
                break;
            case 2:
            case 19:
            case 30:
                h8c h8cVar = profileActivity.D0;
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
                m5c m5cVar = new m5c(18, h8cVar, this.c, z, z2);
                m5cVar.setContentDescriptionValueFirst(true);
                xr5Var = m5cVar;
                break;
            case 3:
                y89 y89Var2 = new y89(this, context, profileActivity, profileActivity.D0);
                profileActivity.x6 = y89Var2;
                y89Var = y89Var2;
                xr5Var = y89Var;
                break;
            case 4:
                y89Var = new gd2(this, context, profileActivity.D0);
                xr5Var = y89Var;
                break;
            case 5:
                View dw3Var = new dw3(context, profileActivity.D0);
                dw3Var.setPadding(cn.M(20.0f), cn.M(4.0f), 0, 0);
                xr5Var = dw3Var;
                break;
            case 6:
                xr5Var = new u48(18, 70, profileActivity.D0, context, false);
                break;
            case 7:
                xr5Var = new qva(context, (dg9) null);
                break;
            case 8:
                if (profileActivity.H4 == -1) {
                    i2 = 9;
                } else {
                    i2 = 6;
                }
                xr5Var = new ewc(i2, 0, profileActivity.D0, this.c, true, false);
                break;
            case 9:
            case 10:
            case 14:
            case 16:
            case 29:
            default:
                s5c s5cVar = new s5c(10, profileActivity.D0, context);
                s5cVar.getTextView().setGravity(1);
                n9c.X(s5cVar.getTextView(), l8c.u6, profileActivity.D0);
                s5cVar.getTextView().setMovementMethod(null);
                s5cVar.setText(cn.E0());
                s5cVar.getTextView().setPadding(0, cn.M(14.0f), 0, cn.M(14.0f));
                xr5Var = s5cVar;
                break;
            case 11:
            case 31:
                if (i == 31) {
                    f = 12.0f;
                } else {
                    f = 6.0f;
                }
                a99Var = new a99(context, cn.M(f));
                a99Var.setTag(-33024);
                xr5Var = a99Var;
                break;
            case 12:
                a99Var = new b99(this, context);
                a99Var.setBackground(new ColorDrawable(0));
                a99Var.setTag(-33024);
                xr5Var = a99Var;
                break;
            case 13:
                if (profileActivity.R.getParent() != null) {
                    ((ViewGroup) profileActivity.R.getParent()).removeView(profileActivity.R);
                }
                View view = profileActivity.R;
                view.setTag(-33024);
                xr5Var = view;
                break;
            case 15:
                y89Var = new d99(this, context, profileActivity.D0);
                xr5Var = y89Var;
                break;
            case 17:
                xr5Var = new s5c(context, profileActivity.D0);
                break;
            case 18:
            case 24:
                if (i == 18) {
                    i4 = 0;
                }
                xr5Var = new sc9(i4, profileActivity.D0, context);
                break;
            case 20:
                xr5Var = new g5c(18, profileActivity.D0, context, false);
                break;
            case 21:
                xr5Var = new fc9(context, profileActivity.D0);
                break;
            case 22:
                xr5Var = new ac9(context, profileActivity.D0);
                break;
            case 23:
                xr5Var = new fa9(profileActivity);
                break;
            case 25:
                FrameLayout frameLayout = new FrameLayout(context);
                f81 f81Var = new f81(profileActivity.D0, context, true);
                f81Var.f();
                f81Var.i(xo6.M0(2131746269, null), false, true);
                f81Var.setOnClickListener(new r89(this, (byte) 1));
                frameLayout.addView(f81Var, mgf.d(-1, 48.0f, 119, 18.0f, 14.0f, 18.0f, 14.0f));
                y89Var = frameLayout;
                xr5Var = y89Var;
                break;
            case 26:
                xr5Var = new s5c(context, profileActivity.D0);
                break;
            case 27:
                xr5Var = new cc(context, profileActivity.D0);
                break;
            case 28:
                View na2Var = new na2(context, (byte) 21);
                na2Var.setTag(-33024);
                xr5Var = na2Var;
                break;
            case 32:
                xr5Var = new s99(profileActivity, context);
                break;
            case 33:
                xr5Var = new ts2(context, profileActivity.D0);
                break;
            case 34:
                FrameLayout frameLayout2 = new FrameLayout(context);
                f81 f81Var2 = new f81(profileActivity.D0, context, true);
                f81Var2.f();
                f81Var2.i(xo6.M0(2131754290, null), false, true);
                f81Var2.setOnClickListener(new r89(this, (byte) 0));
                frameLayout2.addView(f81Var2, mgf.d(-1, 48.0f, 119, 18.0f, 10.0f, 18.0f, 10.0f));
                y89Var = frameLayout2;
                xr5Var = y89Var;
                break;
            case 35:
                i3 = ((e) profileActivity).currentAccount;
                xr5Var = new hd(i3, profileActivity.D0, context);
                break;
        }
        if (i != 13) {
            xr5Var.setLayoutParams(new hp9(-1, -2));
        }
        return new vp9(xr5Var);
    }

    @Override
    public final void y(vp9 vp9Var) {
        View view = vp9Var.a;
        ProfileActivity profileActivity = this.e;
        if (view == profileActivity.R) {
            profileActivity.T = true;
        }
        if (view instanceof m5c) {
            ((m5c) view).a.setLoading(profileActivity.x5);
            ((m5c) view).b.setLoading(profileActivity.x5);
        }
    }

    @Override
    public final void z(vp9 vp9Var) {
        View view = vp9Var.a;
        ProfileActivity profileActivity = this.e;
        if (view == profileActivity.R) {
            profileActivity.T = false;
        }
    }
}
