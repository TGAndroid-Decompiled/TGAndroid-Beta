package defpackage;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.media.MediaMetadataCompat;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewConfiguration;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class e44 implements c99, hhc, sk5, nga, t98, cz7, e1a, kj2, uic, sy2, ex8, i44, cg8, j43, ib8, z11, uub, o7, no5 {
    public final byte a;
    public Object b;

    public e44(byte b) {
        this.a = b;
        switch (b) {
            case 6:
                return;
            case 16:
                this.b = new Bundle();
                return;
            default:
                this.b = new os4(5, 1.0f, false, (byte) 0);
                return;
        }
    }

    @Override
    public final void B(py2 py2Var) {
        cn7 cn7Var = (cn7) this.b;
        cn7Var.x1 = true;
        String str = py2Var.c;
        cn7Var.H1.setText(str);
        cn7Var.H0(str, py2Var);
        cn7Var.x1 = false;
        gl.e3(new vi7(this, (byte) 5), 300L);
        cn7Var.J1.requestFocus();
        bn7 bn7Var = cn7Var.J1;
        bn7Var.setSelection(bn7Var.length());
    }

    @Override
    public final void B0(float f, int i) {
        ArrayList arrayList;
        ro8 ro8Var = (ro8) this.b;
        rab rabVar = ro8Var.d;
        if (rabVar != null && (arrayList = rabVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((rab) ro8Var.d.T.get(i)).P = f;
        }
    }

    @Override
    public final void C(long j, boolean z) {
        ro8 ro8Var = (ro8) this.b;
        if (!z) {
            ro8Var.m(j);
            return;
        }
        bic bicVar = ro8Var.e;
        if (bicVar != null) {
            bicVar.p0(j, true);
        } else if (ro8Var.i()) {
            ro8Var.F.m(j, true);
        } else {
            bic bicVar2 = ro8Var.E;
            if (bicVar2 != null) {
                bicVar2.p0(j, false);
            }
        }
    }

    @Override
    public final TextureView D() {
        return null;
    }

    @Override
    public final void D1(View view, float f, float f2) {
        mk6 mk6Var = (mk6) this.b;
        mk6.n(view, f, f2);
        mk6Var.m(false, false, f);
        mk6Var.invalidate();
    }

    @Override
    public final boolean E() {
        if (gl.D3()) {
            ((ha5) this.b).d1().k(0L, 33, null, null, null, null);
            return true;
        }
        return true;
    }

    @Override
    public final void E1(float f) {
        ro8 ro8Var = (ro8) this.b;
        rab rabVar = ro8Var.d;
        if (rabVar == null) {
            return;
        }
        rabVar.E = f;
        rabVar.j = true;
        ro8Var.w(true);
    }

    @Override
    public final void F(String str) {
        ((rb8) this.b).k0(str);
    }

    @Override
    public final void F0(boolean z) {
        ha8 ha8Var = ((ia8) this.b).a;
        if (ha8Var != null) {
            ((tc8) ha8Var).b(z);
        }
    }

    @Override
    public final void G(float f) {
        he8 he8Var = (he8) this.b;
        y88.e(he8Var.z1).k(String.valueOf(w01.a.indexOf(he8Var.G0.getCurrentBrush())), f);
        yib yibVar = he8Var.u1;
        yibVar.c = f;
        he8Var.u0(yibVar, null);
    }

    public final void H(int r23, int r24, defpackage.lb3 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e44.H(int, int, lb3):void");
    }

    @Override
    public final void H0(float f) {
        ro8 ro8Var = (ro8) this.b;
        rab rabVar = ro8Var.d;
        if (rabVar == null) {
            return;
        }
        rabVar.P = f;
        ro8Var.b();
    }

    @Override
    public final void J(y57 y57Var) {
        ((teb) ((m88) this.b).A1).f(false);
    }

    public final void K(int i, long j) {
        an6 an6Var = (an6) this.b;
        boolean z = false;
        if (i != 136) {
            if (i != 137) {
                if (i != 145) {
                    if (i != 146) {
                        if (i != 240) {
                            if (i != 241) {
                                if (i != 20529) {
                                    if (i != 20530) {
                                        if (i != 29636) {
                                            if (i != 29637) {
                                                switch (i) {
                                                    case 131:
                                                        int i2 = (int) j;
                                                        if (i2 != 1) {
                                                            if (i2 != 2) {
                                                                if (i2 != 17) {
                                                                    if (i2 != 33) {
                                                                        an6Var.h(i);
                                                                        an6Var.B.f = -1;
                                                                        return;
                                                                    }
                                                                    an6Var.h(i);
                                                                    an6Var.B.f = 5;
                                                                    return;
                                                                }
                                                                an6Var.h(i);
                                                                an6Var.B.f = 3;
                                                                return;
                                                            }
                                                            an6Var.h(i);
                                                            an6Var.B.f = 1;
                                                            return;
                                                        }
                                                        an6Var.h(i);
                                                        an6Var.B.f = 2;
                                                        return;
                                                    case 152:
                                                        wm6 k = an6Var.k(i);
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        k.d = z;
                                                        return;
                                                    case 155:
                                                        an6Var.X = an6Var.p(j);
                                                        return;
                                                    case 159:
                                                        an6Var.h(i);
                                                        an6Var.B.Q = (int) j;
                                                        return;
                                                    case 176:
                                                        an6Var.h(i);
                                                        an6Var.B.o = (int) j;
                                                        return;
                                                    case 179:
                                                        if (!an6Var.C) {
                                                            an6Var.g(i);
                                                            an6Var.H = an6Var.p(j);
                                                            return;
                                                        }
                                                        return;
                                                    case 186:
                                                        an6Var.h(i);
                                                        an6Var.B.p = (int) j;
                                                        return;
                                                    case 215:
                                                        an6Var.h(i);
                                                        an6Var.B.d = (int) j;
                                                        return;
                                                    case 231:
                                                        an6Var.T = an6Var.p(j);
                                                        return;
                                                    case 238:
                                                        an6Var.e0 = (int) j;
                                                        return;
                                                    case 247:
                                                        if (!an6Var.C) {
                                                            an6Var.g(i);
                                                            an6Var.I = (int) j;
                                                            return;
                                                        }
                                                        return;
                                                    case 251:
                                                        an6Var.f0 = true;
                                                        return;
                                                    case 16871:
                                                        an6Var.h(i);
                                                        an6Var.B.i = (int) j;
                                                        return;
                                                    case 16980:
                                                        if (j != 3) {
                                                            throw e08.a("ContentCompAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17029:
                                                        if (j < 1 || j > 2) {
                                                            throw e08.a("DocTypeReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17143:
                                                        if (j != 1) {
                                                            throw e08.a("EBMLReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18401:
                                                        if (j != 5) {
                                                            throw e08.a("ContentEncAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18408:
                                                        if (j != 1) {
                                                            throw e08.a("AESSettingsCipherMode " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 21420:
                                                        an6Var.E = j + an6Var.u;
                                                        return;
                                                    case 21432:
                                                        int i3 = (int) j;
                                                        an6Var.h(i);
                                                        if (i3 != 0) {
                                                            if (i3 != 1) {
                                                                if (i3 != 3) {
                                                                    if (i3 == 15) {
                                                                        an6Var.B.z = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                an6Var.B.z = 1;
                                                                return;
                                                            }
                                                            an6Var.B.z = 2;
                                                            return;
                                                        }
                                                        an6Var.B.z = 0;
                                                        return;
                                                    case 21680:
                                                        an6Var.h(i);
                                                        an6Var.B.r = (int) j;
                                                        return;
                                                    case 21682:
                                                        an6Var.h(i);
                                                        an6Var.B.t = (int) j;
                                                        return;
                                                    case 21690:
                                                        an6Var.h(i);
                                                        an6Var.B.s = (int) j;
                                                        return;
                                                    case 21930:
                                                        an6Var.h(i);
                                                        zm6 zm6Var = an6Var.B;
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        zm6Var.a0 = z;
                                                        return;
                                                    case 21938:
                                                        an6Var.h(i);
                                                        an6Var.B.q = (int) j;
                                                        return;
                                                    case 21998:
                                                        an6Var.h(i);
                                                        an6Var.B.h = (int) j;
                                                        return;
                                                    case 22186:
                                                        an6Var.h(i);
                                                        an6Var.B.U = j;
                                                        return;
                                                    case 22203:
                                                        an6Var.h(i);
                                                        an6Var.B.V = j;
                                                        return;
                                                    case 25188:
                                                        an6Var.h(i);
                                                        an6Var.B.R = (int) j;
                                                        return;
                                                    case 30114:
                                                        an6Var.g0 = j;
                                                        return;
                                                    case 30321:
                                                        an6Var.h(i);
                                                        int i4 = (int) j;
                                                        if (i4 != 0) {
                                                            if (i4 != 1) {
                                                                if (i4 != 2) {
                                                                    if (i4 == 3) {
                                                                        an6Var.B.u = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                an6Var.B.u = 2;
                                                                return;
                                                            }
                                                            an6Var.B.u = 1;
                                                            return;
                                                        }
                                                        an6Var.B.u = 0;
                                                        return;
                                                    case 2352003:
                                                        an6Var.h(i);
                                                        an6Var.B.g = (int) j;
                                                        return;
                                                    case 2807729:
                                                        an6Var.v = j;
                                                        return;
                                                    default:
                                                        switch (i) {
                                                            case 21945:
                                                                an6Var.h(i);
                                                                int i5 = (int) j;
                                                                if (i5 != 1) {
                                                                    if (i5 == 2) {
                                                                        an6Var.B.C = 1;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                an6Var.B.C = 2;
                                                                return;
                                                            case 21946:
                                                                an6Var.h(i);
                                                                int g = km2.g((int) j);
                                                                if (g != -1) {
                                                                    an6Var.B.B = g;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21947:
                                                                an6Var.h(i);
                                                                int f = km2.f((int) j);
                                                                if (f != -1) {
                                                                    an6Var.B.A = f;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21948:
                                                                an6Var.h(i);
                                                                an6Var.B.D = (int) j;
                                                                return;
                                                            case 21949:
                                                                an6Var.h(i);
                                                                an6Var.B.E = (int) j;
                                                                return;
                                                            default:
                                                                return;
                                                        }
                                                }
                                            }
                                            an6Var.h(i);
                                            an6Var.B.e = j;
                                            return;
                                        }
                                        an6Var.k(i).a = j;
                                        return;
                                    } else if (j != 1) {
                                        throw e08.a("ContentEncodingScope " + j + " not supported", null);
                                    } else {
                                        return;
                                    }
                                } else if (j != 0) {
                                    throw e08.a("ContentEncodingOrder " + j + " not supported", null);
                                } else {
                                    return;
                                }
                            } else if (!an6Var.C) {
                                an6Var.g(i);
                                if (an6Var.J == -1) {
                                    an6Var.J = j;
                                    return;
                                }
                                return;
                            } else {
                                return;
                            }
                        } else if (!an6Var.C) {
                            an6Var.g(i);
                            if (an6Var.K == -1) {
                                an6Var.K = j;
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                    an6Var.k(i).c = j;
                    return;
                }
                an6Var.k(i).b = j;
                return;
            }
            an6Var.k(i).e = j;
            return;
        }
        an6Var.h(i);
        zm6 zm6Var2 = an6Var.B;
        if (j == 1) {
            z = true;
        }
        zm6Var2.b0 = z;
    }

    @Override
    public final q44 L() {
        return ((ndb) this.b).t0;
    }

    @Override
    public final void L0() {
        ha8 ha8Var = ((ia8) this.b).a;
        if (ha8Var != null) {
            PhotoViewer photoViewer = ((tc8) ha8Var).a;
            if (photoViewer.d2 == 1) {
                photoViewer.H2 = true;
                photoViewer.B2();
            }
        }
    }

    public final void M() {
        ((gq4) this.b).d.R();
    }

    public final void N(ji6 ji6Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        ui6 ui6Var = (ui6) this.b;
        boolean z5 = true;
        ui6Var.O = true;
        vi6 vi6Var = ui6Var.h0;
        vi6Var.K = false;
        vi6Var.A1(0, false);
        if (gl.M1()) {
            if (vi6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                z = true;
            } else {
                z = false;
            }
            if (vi6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 28 && vi6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") != 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (i >= 26 && vi6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") != 0) {
                z4 = false;
            } else {
                z4 = true;
            }
            ri6 ri6Var = ui6Var.a;
            if (ri6Var != null && "888".equals(ri6Var.getText())) {
                z = true;
                z2 = true;
                z3 = true;
                z4 = true;
            }
            if (vi6Var.w) {
                vi6Var.r.clear();
                if (!z) {
                    vi6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z2) {
                    vi6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z3) {
                    vi6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z4 && i >= 26) {
                    vi6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!vi6Var.r.isEmpty()) {
                    SharedPreferences e1 = ce7.e1();
                    if (!e1.getBoolean("firstlogin", true) && !vi6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !vi6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            vi6Var.getParentActivity().requestPermissions((String[]) vi6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            yc4.g(e, true);
                            return;
                        }
                    }
                    e1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vi6Var.getParentActivity());
                    alertDialog$Builder.j(sc6.M0(2131751728, "Continue"), null);
                    int i2 = 2131623958;
                    hd hdVar = alertDialog$Builder.a;
                    if (!z && (!z2 || !z3)) {
                        hdVar.U = sc6.M0(2131754259, "AllowReadCallAndLog");
                    } else if (z2 && z3) {
                        hdVar.U = sc6.M0(2131754260, "AllowReadCall");
                        i2 = 2131624067;
                    } else {
                        hdVar.U = sc6.M0(2131754258, "AllowReadCallLog");
                    }
                    int i3 = pqb.L5;
                    alertDialog$Builder.l(i2, 46, pqb.w0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    vi6Var.h = vi6Var.showDialog(hdVar);
                    ui6Var.O = true;
                    return;
                }
            }
            z5 = true;
        }
        ti6 ti6Var = new ti6((byte) 0, this, ji6Var);
        int i4 = ji6.G;
        ji6Var.h.f(z5, z5);
        gl.e3(ti6Var, 400L);
    }

    public final void O(int i) {
        boolean z;
        TLRPC.TL_exportedNoPaidMessagesToken c;
        d29 d29Var = ((z19) this.b).e;
        if (d29Var != null && d29Var.d != i) {
            boolean z2 = true;
            byte b = i;
            b = i;
            if (d29Var.c.d && i == 2) {
                b = 1;
            }
            d29Var.d = b;
            SharedPreferences.Editor edit = d29Var.f().edit();
            if (d29Var.d == 2) {
                z = true;
            } else {
                z = false;
            }
            edit.putBoolean("qrNoPaidPermanent", z).apply();
            byte b2 = d29Var.d;
            if (b2 == 0) {
                if (d29Var.n != 0) {
                    ConnectionsManager.getInstance(d29Var.a).cancelRequest(d29Var.n, true);
                    d29Var.n = 0;
                    return;
                }
                return;
            }
            if (b2 == 2 && (c = d29Var.c()) != null) {
                d29Var.f = c;
                d29Var.b.setFreeLink(d29Var.d(c));
            }
            if (d29Var.d != 1) {
                z2 = false;
            }
            d29Var.n(false, z2);
        }
    }

    @Override
    public final void O1(float f, int i) {
        ArrayList arrayList;
        ro8 ro8Var = (ro8) this.b;
        rab rabVar = ro8Var.d;
        if (rabVar != null && (arrayList = rabVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((rab) ro8Var.d.T.get(i)).W = f;
        }
    }

    public final void P(dx6 dx6Var, iw6 iw6Var, ArrayList arrayList) {
        x05 x05Var = (x05) this.b;
        if (dx6Var == x05Var.y && iw6Var != null) {
            mx6 mx6Var = x05Var.x.a;
            String d = iw6Var.d();
            nx6 nx6Var = new nx6(mx6Var, d, x05Var.b(mx6Var, d), false);
            nx6Var.i(iw6Var);
            if (x05Var.d != nx6Var) {
                x05Var.h(x05Var, nx6Var, x05Var.y, 3, x05Var.x, arrayList);
                x05Var.x = null;
                x05Var.y = null;
            }
        } else if (dx6Var == x05Var.e) {
            if (iw6Var != null) {
                x05Var.n(x05Var.d, iw6Var);
            }
            x05Var.d.n(arrayList);
        }
    }

    @Override
    public final void P1(float f) {
        rab rabVar = ((ro8) this.b).d;
        if (rabVar == null) {
            return;
        }
        rabVar.a0 = f;
        rabVar.j = true;
    }

    public final void Q(String str, Bitmap bitmap) {
        ps psVar = MediaMetadataCompat.d;
        if (psVar.containsKey(str) && ((Integer) psVar.get(str)).intValue() != 2) {
            kr5.i(me4.y("The ", str, " key cannot be used to put a Bitmap"));
        } else {
            ((Bundle) this.b).putParcelable(str, bitmap);
        }
    }

    public final void R(long j) {
        ps psVar = MediaMetadataCompat.d;
        if (psVar.containsKey("android.media.metadata.DURATION") && ((Integer) psVar.get("android.media.metadata.DURATION")).intValue() != 0) {
            kr5.i("The android.media.metadata.DURATION key cannot be used to put a long");
        } else {
            ((Bundle) this.b).putLong("android.media.metadata.DURATION", j);
        }
    }

    public final void S(String str, String str2) {
        ps psVar = MediaMetadataCompat.d;
        if (psVar.containsKey(str) && ((Integer) psVar.get(str)).intValue() != 1) {
            kr5.i(me4.y("The ", str, " key cannot be used to put a String"));
        } else {
            ((Bundle) this.b).putCharSequence(str, str2);
        }
    }

    @Override
    public final void S1() {
        ((ro8) this.b).p(null);
    }

    public final void T(long j, int i, long j2) {
        an6 an6Var = (an6) this.b;
        an6Var.q0.getClass();
        if (i != 128) {
            if (i != 160) {
                if (i != 174) {
                    if (i != 187) {
                        if (i != 19899) {
                            if (i != 20533) {
                                if (i != 408125543) {
                                    if (i != 475249515) {
                                        if (i != 524531317) {
                                            if (i != 182) {
                                                if (i == 183 && !an6Var.C) {
                                                    an6Var.g(i);
                                                    an6Var.I = -1;
                                                    an6Var.J = -1L;
                                                    an6Var.K = -1L;
                                                    return;
                                                }
                                                return;
                                            }
                                            ?? obj = new Object();
                                            obj.b = -9223372036854775807L;
                                            obj.c = -9223372036854775807L;
                                            an6Var.A = obj;
                                            return;
                                        } else if (an6Var.P != -1 && !an6Var.S) {
                                            an6Var.Q = true;
                                            return;
                                        } else {
                                            an6Var.m();
                                            return;
                                        }
                                    } else if (!an6Var.C) {
                                        an6Var.G = true;
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                long j3 = an6Var.u;
                                if (j3 != -1 && j3 != j) {
                                    throw e08.a("Multiple Segment elements not supported", null);
                                }
                                an6Var.u = j;
                                an6Var.t = j2;
                                return;
                            }
                            an6Var.h(i);
                            an6Var.B.j = true;
                            return;
                        }
                        an6Var.D = -1;
                        an6Var.E = -1L;
                        return;
                    } else if (!an6Var.C) {
                        an6Var.g(i);
                        an6Var.H = -9223372036854775807L;
                        return;
                    } else {
                        return;
                    }
                }
                ?? obj2 = new Object();
                obj2.o = -1;
                obj2.p = -1;
                obj2.q = -1;
                obj2.r = -1;
                obj2.s = -1;
                obj2.t = 0;
                obj2.u = -1;
                obj2.v = 0.0f;
                obj2.w = 0.0f;
                obj2.x = 0.0f;
                obj2.y = null;
                obj2.z = -1;
                obj2.A = -1;
                obj2.B = -1;
                obj2.C = -1;
                obj2.D = 1000;
                obj2.E = 200;
                obj2.F = -1.0f;
                obj2.G = -1.0f;
                obj2.H = -1.0f;
                obj2.I = -1.0f;
                obj2.J = -1.0f;
                obj2.K = -1.0f;
                obj2.L = -1.0f;
                obj2.M = -1.0f;
                obj2.N = -1.0f;
                obj2.O = -1.0f;
                obj2.Q = 1;
                obj2.R = -1;
                obj2.S = -1;
                obj2.T = 8000;
                obj2.U = 0L;
                obj2.V = 0L;
                obj2.X = false;
                obj2.b0 = true;
                obj2.c0 = "eng";
                an6Var.B = obj2;
                obj2.a = an6Var.y;
                return;
            }
            an6Var.f0 = false;
            an6Var.g0 = 0L;
            return;
        }
        an6Var.k(i).h = null;
        an6Var.k(i).i = null;
    }

    @Override
    public final boolean T0(float f, float f2) {
        mk6 mk6Var = (mk6) this.b;
        View view = null;
        mk6Var.P = null;
        int childCount = mk6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = mk6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        if (view != null && !mk6Var.Q.contains(view)) {
            return true;
        }
        return false;
    }

    public final void U(int i, String str) {
        an6 an6Var = (an6) this.b;
        if (i != 133) {
            if (i != 134) {
                if (i != 17026) {
                    if (i != 17276) {
                        if (i != 21358) {
                            if (i != 2274716) {
                                return;
                            }
                            an6Var.h(i);
                            an6Var.B.c0 = str;
                            return;
                        }
                        an6Var.h(i);
                        an6Var.B.b = str;
                        return;
                    }
                    an6Var.k(i).i = str;
                    return;
                } else if (!"webm".equals(str) && !"matroska".equals(str)) {
                    throw e08.a("DocType " + str + " not supported", null);
                } else {
                    an6Var.y = str.equals("webm");
                    return;
                }
            }
            an6Var.h(i);
            an6Var.B.c = str;
            return;
        }
        an6Var.k(i).h = str;
    }

    @Override
    public final void V() {
        ro8 ro8Var = (ro8) this.b;
        ro8Var.s(null, null, true);
        jeb jebVar = ((ydb) ro8Var).D0;
        ydb ydbVar = jebVar.Y0;
        if (ydbVar != null) {
            ydbVar.s(null, null, true);
        }
        ndb ndbVar = jebVar.w1;
        if (ndbVar != null) {
            ndbVar.n0();
        }
        zdb zdbVar = jebVar.d1;
        if (zdbVar != null) {
            zdbVar.setHasRoundVideo(false);
        }
        rab rabVar = jebVar.L1;
        if (rabVar != null) {
            File file = rabVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                rabVar = jebVar.L1;
                rabVar.o0 = null;
            }
            if (rabVar.p0 != null) {
                try {
                    new File(jebVar.L1.p0).delete();
                } catch (Exception unused2) {
                }
                jebVar.L1.p0 = null;
            }
        }
    }

    @Override
    public final void W() {
        RectF rectF = ProfileActivity.Z6;
        ww9.d(new jl8((ProfileActivity) this.b, (byte) 3));
    }

    @Override
    public final boolean W0(View view, float f, float f2) {
        mk6 mk6Var = (mk6) this.b;
        mk6.n(view, f, f2);
        gl.r(mk6Var.I);
        mk6.k(mk6Var);
        mk6Var.m(true, false, f);
        mk6Var.invalidate();
        mk6Var.R.a(true, true);
        return true;
    }

    @Override
    public final void X(boolean z, float f) {
        ro8 ro8Var = (ro8) this.b;
        rab rabVar = ro8Var.d;
        if (rabVar != null) {
            rabVar.Z = f;
            rabVar.j = true;
            bic bicVar = ro8Var.e;
            if (bicVar != null && bicVar.U() != -9223372036854775807L) {
                ro8Var.m(f * ((float) ro8Var.e.U()));
            }
        }
    }

    @Override
    public final boolean Y1() {
        return true;
    }

    @Override
    public final void Z1(float f) {
        ro8 ro8Var = (ro8) this.b;
        rab rabVar = ro8Var.d;
        if (rabVar == null) {
            return;
        }
        rabVar.t0 = f;
        rabVar.j = true;
        ro8Var.y(true);
    }

    @Override
    public final void b() {
        rb8 rb8Var = (rb8) this.b;
        rb8Var.a.a0();
        rb8Var.b.a0();
    }

    @Override
    public final void b0() {
        ha8 ha8Var = ((ia8) this.b).a;
        if (ha8Var != null) {
            ((tc8) ha8Var).a.f0.invalidate();
        }
    }

    @Override
    public final void b1(long j) {
        ro8 ro8Var = (ro8) this.b;
        rab rabVar = ro8Var.d;
        if (rabVar == null) {
            return;
        }
        rabVar.r0 = j;
        rabVar.j = true;
        ro8Var.y(true);
    }

    @Override
    public final void b2(int i, long j) {
        ArrayList arrayList;
        ro8 ro8Var = (ro8) this.b;
        rab rabVar = ro8Var.d;
        if (rabVar != null && (arrayList = rabVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((rab) ro8Var.d.T.get(i)).X = j;
        }
    }

    @Override
    public final void c(a21 a21Var, k11 k11Var, fv0 fv0Var, d52 d52Var) {
        ((yf8) this.b).g(true, k11Var, fv0Var, d52Var);
    }

    @Override
    public final boolean mo8d(float f, float f2, int i, View view) {
        vh4 vh4Var = (vh4) this.b;
        if (view instanceof mha) {
            vh4Var.f(((mha) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof pha) {
            vh4Var.f(((pha) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof iha) {
            vh4Var.f(((iha) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof ex2) {
            vh4Var.f(((ex2) view).getMessageObject(), view, 0);
            return true;
        } else {
            if (view instanceof xf3) {
                if (!vh4Var.p0.u()) {
                    xf3 xf3Var = (xf3) view;
                    if (xf3Var.a0(f)) {
                        vh4Var.j0.B(xf3Var);
                        return true;
                    }
                }
                vh4Var.f(((xf3) view).getMessage(), view, 0);
            }
            return true;
        }
    }

    @Override
    public final void e() {
        ndb ndbVar = (ndb) this.b;
        ndbVar.C0(null, true);
        if (ndbVar.w0) {
            jeb jebVar = ndbVar.o2;
            jebVar.d1.f.d();
            jebVar.l0(-1, false, true);
            ndbVar.w0 = false;
        }
        ndbVar.N0(false);
    }

    @Override
    public final boolean e0() {
        return false;
    }

    @Override
    public final void e1(boolean z) {
        zr9 zr9Var;
        jeb jebVar = ((ydb) ((ro8) this.b)).D0;
        ndb ndbVar = jebVar.w1;
        if (ndbVar != null) {
            zr9 zr9Var2 = null;
            if (!z) {
                if (ndbVar.getSelectedEntity() instanceof zr9) {
                    jebVar.w1.C0(null, true);
                }
            } else if (!(ndbVar.getSelectedEntity() instanceof zr9)) {
                vy7 vy7Var = jebVar.w1.B0;
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 < vy7Var.getChildCount()) {
                        View childAt = vy7Var.getChildAt(i2);
                        if (childAt instanceof zr9) {
                            zr9Var = (zr9) childAt;
                            break;
                        }
                        i2++;
                    } else {
                        zr9Var = null;
                        break;
                    }
                }
                if (zr9Var != null) {
                    ndb ndbVar2 = jebVar.w1;
                    vy7 vy7Var2 = ndbVar2.B0;
                    while (true) {
                        if (i >= vy7Var2.getChildCount()) {
                            break;
                        }
                        View childAt2 = vy7Var2.getChildAt(i);
                        if (childAt2 instanceof zr9) {
                            zr9Var2 = (zr9) childAt2;
                            break;
                        }
                        i++;
                    }
                    ndbVar2.C0(zr9Var2, true);
                }
            }
        }
    }

    @Override
    public final void f() {
        ((vh4) this.b).j0.finish();
    }

    @Override
    public final void g(int i) {
        tl2 tl2Var = ((ro8) this.b).F;
        if (tl2Var != null) {
            ArrayList arrayList = tl2Var.h;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                sl2 sl2Var = (sl2) obj;
                if (sl2Var.a == i) {
                    sl2Var.b.e(true, 1.0f);
                    tl2Var.invalidate();
                    return;
                }
            }
        }
    }

    @Override
    public final void g2(long j) {
        ro8 ro8Var = (ro8) this.b;
        rab rabVar = ro8Var.d;
        if (rabVar == null) {
            return;
        }
        rabVar.D = j;
        rabVar.j = true;
        ro8Var.w(true);
    }

    @Override
    public final float get() {
        he8 he8Var = (he8) this.b;
        w01 currentBrush = he8Var.G0.getCurrentBrush();
        int i = he8Var.z1;
        if (currentBrush == null) {
            return y88.e(i).i;
        }
        return y88.e(i).f(String.valueOf(w01.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override
    public final long getLongPressDuration() {
        return (ViewConfiguration.getLongPressTimeout() * 750) / 1000;
    }

    @Override
    public final void h(float f) {
        ((vh4) this.b).j0.p(f);
    }

    @Override
    public final int i0() {
        return 0;
    }

    @Override
    public final void invalidate() {
        switch (this.a) {
            case 2:
                ((um4) this.b).o.invalidate();
                return;
            default:
                ((PhotoViewer) this.b).f0.invalidate();
                return;
        }
    }

    @Override
    public final void j(View view, float f, float f2) {
        mk6 mk6Var = (mk6) this.b;
        mk6.n(view, f, f2);
        mk6Var.m(false, true, f);
        gl.e3(mk6Var.I, 450L);
        View view2 = mk6Var.P;
        if (view2 != null) {
            view2.performClick();
        }
        mk6Var.P = null;
        mk6Var.invalidate();
        mk6Var.R.a(false, true);
    }

    @Override
    public final void k(y57 y57Var) {
        ((teb) ((m88) this.b).A1).f(true);
    }

    @Override
    public final void l() {
        ((ir7) this.b).a();
    }

    @Override
    public final void m(ArrayList arrayList) {
        ((yo5) this.b).e(arrayList, false);
    }

    @Override
    public final void m0(float f) {
        ro8 ro8Var = (ro8) this.b;
        rab rabVar = ro8Var.d;
        if (rabVar == null) {
            return;
        }
        rabVar.s0 = f;
        rabVar.j = true;
        ro8Var.y(true);
    }

    @Override
    public final void o(boolean z, float f) {
        String a0;
        r96 r96Var = (r96) this.b;
        t96 t96Var = r96Var.E;
        int round = Math.round(f * 100.0f);
        if (round != l96.c()) {
            l96.g = bwe.b(round, 0, 100);
            l96.k();
            l96.d(false);
            t96Var.b0();
            ArrayList arrayList = t96Var.s;
            if (arrayList.isEmpty()) {
                t96Var.a0();
            } else if (arrayList.size() >= 2) {
                if (l96.c() <= 0) {
                    a0 = sc6.M0(2131748617, null);
                } else if (l96.c() >= 100) {
                    a0 = sc6.M0(2131748616, null);
                } else {
                    a0 = sc6.a0(null, null, 2131748618, String.format("%d%%", Integer.valueOf(l96.c())));
                }
                arrayList.set(1, new n96(2, 0, 0, 0, a0));
                t96Var.d.g(1);
            }
            if (round <= 0 || round >= 100) {
                try {
                    r96Var.performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override
    public final void onFirstFrameRendered() {
        go6 go6Var = (go6) this.b;
        Surface surface = go6Var.v1;
        if (surface != null) {
            go6Var.c1.s(surface);
            go6Var.y1 = true;
        }
    }

    @Override
    public final void p() {
        go6 go6Var = (go6) this.b;
        if (go6Var.v1 != null) {
            go6Var.Y0(0, 1);
        }
    }

    @Override
    public final void p1(float f, int i) {
        ArrayList arrayList;
        ro8 ro8Var = (ro8) this.b;
        rab rabVar = ro8Var.d;
        if (rabVar != null && (arrayList = rabVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((rab) ro8Var.d.T.get(i)).V = f;
        }
    }

    @Override
    public final void q(a21 a21Var, k11 k11Var, l11 l11Var, gw gwVar) {
        ((yf8) this.b).g(false, k11Var, l11Var, gwVar);
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
        gv8 gv8Var = ((jv8) this.b).h.H0;
        if (gv8Var != null) {
            gv8Var.d();
        }
    }

    @Override
    public final void s(View view, float f, float f2) {
        mk6 mk6Var = (mk6) this.b;
        mk6.n(view, f, f2);
        mk6Var.m(false, true, f);
        gl.e3(mk6Var.I, 450L);
        mk6Var.P = null;
        mk6Var.invalidate();
        mk6Var.R.a(false, true);
    }

    @Override
    public final void s1(float f) {
        ro8 ro8Var = (ro8) this.b;
        rab rabVar = ro8Var.d;
        if (rabVar == null) {
            return;
        }
        rabVar.F = f;
        rabVar.j = true;
        ro8Var.w(true);
    }

    @Override
    public final void t(float f) {
        ro8 ro8Var = (ro8) this.b;
        rab rabVar = ro8Var.d;
        if (rabVar == null) {
            return;
        }
        rabVar.u0 = f;
        rabVar.j = true;
        ro8Var.b();
    }

    @Override
    public final void t0(boolean z) {
        ((ia8) this.b).c.setAspectLock(z);
    }

    @Override
    public final void v0(boolean z) {
        ro8 ro8Var = (ro8) this.b;
        if (ro8Var.i()) {
            ro8Var.F.getClass();
        }
        ro8Var.x(-4, z);
    }

    @Override
    public final void w() {
        f74 f74Var = ((go6) this.b).Y;
        if (f74Var != null) {
            f74Var.a();
        }
    }

    @Override
    public final void y(float f) {
        ro8 ro8Var = (ro8) this.b;
        rab rabVar = ro8Var.d;
        if (rabVar == null) {
            return;
        }
        rabVar.G = f;
        rabVar.j = true;
        ro8Var.b();
    }

    @Override
    public final void y0() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ((yo5) this.b).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void A() {
    }

    @Override
    public final void p0() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void x0() {
    }

    @Override
    public final void a(xic xicVar) {
    }

    @Override
    public final void i(qr7 qr7Var) {
    }

    public e44(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public e44(MediaMetadataCompat mediaMetadataCompat) {
        this.a = (byte) 16;
        Bundle bundle = new Bundle(mediaMetadataCompat.a);
        this.b = bundle;
        vy6.D(bundle);
    }

    @Override
    public final void I(float f, float f2) {
    }

    @Override
    public final void n(float f, float f2) {
    }

    @Override
    public final void z(int i, Drawable drawable) {
    }

    @Override
    public final void v(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
