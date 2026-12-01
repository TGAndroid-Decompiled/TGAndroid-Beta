package defpackage;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.support.v4.media.MediaMetadataCompat;
import android.util.Log;
import android.view.GestureDetector;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewConfiguration;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PhotoViewer;
public final class tq3 implements l19, th4, jv7, rp4, r9, wm5, yia, ec8, n18, n3a, ek2, hlc, nz2, qz8, h54, oi8, g53, sd8, ujc, k21, gxb {
    public Object a;

    public tq3(MediaMetadataCompat mediaMetadataCompat) {
        Bundle bundle = new Bundle(mediaMetadataCompat.a);
        this.a = bundle;
        v07.E(bundle);
    }

    @Override
    public final Cursor A(Uri uri, String[] strArr, String[] strArr2) {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.a;
        if (contentProviderClient == null) {
            return null;
        }
        try {
            return contentProviderClient.query(uri, strArr, "query = ?", strArr2, null, null);
        } catch (RemoteException e) {
            Log.w("FontsProvider", "Unable to query the content provider", e);
            return null;
        }
    }

    @Override
    public final TextureView B() {
        return null;
    }

    @Override
    public final void C(long j, boolean z) {
        dr8 dr8Var = (dr8) this.a;
        if (!z) {
            dr8Var.m(j);
            return;
        }
        okc okcVar = dr8Var.e;
        if (okcVar != null) {
            okcVar.p0(j, true);
        } else if (dr8Var.i()) {
            dr8Var.F.m(j, true);
        } else {
            okc okcVar2 = dr8Var.E;
            if (okcVar2 != null) {
                okcVar2.p0(j, false);
            }
        }
    }

    @Override
    public final void C0(java.lang.Object r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tq3.C0(java.lang.Object):void");
    }

    @Override
    public final boolean D() {
        return !((ur6) this.a).p.r();
    }

    @Override
    public final p54 E() {
        return ((yfb) this.a).z0;
    }

    @Override
    public final void E0(float f, int i) {
        ArrayList arrayList;
        dr8 dr8Var = (dr8) this.a;
        cdb cdbVar = dr8Var.d;
        if (cdbVar != null && (arrayList = cdbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((cdb) dr8Var.d.T.get(i)).P = f;
        }
    }

    @Override
    public final void F(float f) {
        tg8 tg8Var = (tg8) this.a;
        jb8.e(tg8Var.F1).k(String.valueOf(h11.a.indexOf(tg8Var.M0.getCurrentBrush())), f);
        klb klbVar = tg8Var.A1;
        klbVar.c = f;
        tg8Var.v0(klbVar, null);
    }

    @Override
    public final boolean G() {
        if (gl.D3()) {
            ((jc5) this.a).X0().k(0L, 33, null, null, null, null);
            return true;
        }
        return true;
    }

    @Override
    public final void G1(View view, float f, float f2) {
        om6 om6Var = (om6) this.a;
        om6.n(view, f, f2);
        om6Var.m(false, false, f);
        om6Var.invalidate();
    }

    public final void H(int r23, int r24, defpackage.ic3 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tq3.H(int, int, ic3):void");
    }

    @Override
    public final void H1(float f) {
        dr8 dr8Var = (dr8) this.a;
        cdb cdbVar = dr8Var.d;
        if (cdbVar == null) {
            return;
        }
        cdbVar.E = f;
        cdbVar.j = true;
        dr8Var.w(true);
    }

    public final l35 J() {
        s26 s26Var = (s26) this.a;
        w1f.j("no included points", !Double.isNaN(s26Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(s26Var.b, s26Var.d), new LatLng(s26Var.c, s26Var.e));
        ?? obj = new Object();
        obj.a = latLngBounds;
        return obj;
    }

    public final StringBuilder K() {
        y1 y1Var = (y1) this.a;
        if (y1Var instanceof j28) {
            StringBuilder sb = ((j28) y1Var).b.b;
            if (sb.length() != 0) {
                return sb;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void K0(float f) {
        dr8 dr8Var = (dr8) this.a;
        cdb cdbVar = dr8Var.d;
        if (cdbVar == null) {
            return;
        }
        cdbVar.P = f;
        dr8Var.b();
    }

    public final tq3 L(bn5 bn5Var) {
        s26 s26Var = (s26) this.a;
        LatLng latLng = new LatLng(bn5Var.a, bn5Var.b);
        s26Var.getClass();
        double d = s26Var.b;
        double d2 = latLng.a;
        s26Var.b = Math.min(d, d2);
        s26Var.c = Math.max(s26Var.c, d2);
        boolean isNaN = Double.isNaN(s26Var.d);
        double d3 = latLng.b;
        if (isNaN) {
            s26Var.d = d3;
            s26Var.e = d3;
            return this;
        }
        double d4 = s26Var.d;
        double d5 = s26Var.e;
        if (d4 > d5 ? !(d4 <= d3 || d3 <= d5) : !(d4 <= d3 && d3 <= d5)) {
            if (((d4 - d3) + 360.0d) % 360.0d < ((d3 - d5) + 360.0d) % 360.0d) {
                s26Var.d = d3;
                return this;
            }
            s26Var.e = d3;
        }
        return this;
    }

    public final void M(int i, long j) {
        bp6 bp6Var = (bp6) this.a;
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
                                                                        bp6Var.h(i);
                                                                        bp6Var.B.f = -1;
                                                                        return;
                                                                    }
                                                                    bp6Var.h(i);
                                                                    bp6Var.B.f = 5;
                                                                    return;
                                                                }
                                                                bp6Var.h(i);
                                                                bp6Var.B.f = 3;
                                                                return;
                                                            }
                                                            bp6Var.h(i);
                                                            bp6Var.B.f = 1;
                                                            return;
                                                        }
                                                        bp6Var.h(i);
                                                        bp6Var.B.f = 2;
                                                        return;
                                                    case 152:
                                                        xo6 k = bp6Var.k(i);
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        k.d = z;
                                                        return;
                                                    case 155:
                                                        bp6Var.X = bp6Var.p(j);
                                                        return;
                                                    case 159:
                                                        bp6Var.h(i);
                                                        bp6Var.B.Q = (int) j;
                                                        return;
                                                    case 176:
                                                        bp6Var.h(i);
                                                        bp6Var.B.o = (int) j;
                                                        return;
                                                    case 179:
                                                        if (!bp6Var.C) {
                                                            bp6Var.g(i);
                                                            bp6Var.H = bp6Var.p(j);
                                                            return;
                                                        }
                                                        return;
                                                    case 186:
                                                        bp6Var.h(i);
                                                        bp6Var.B.p = (int) j;
                                                        return;
                                                    case 215:
                                                        bp6Var.h(i);
                                                        bp6Var.B.d = (int) j;
                                                        return;
                                                    case 231:
                                                        bp6Var.T = bp6Var.p(j);
                                                        return;
                                                    case 238:
                                                        bp6Var.e0 = (int) j;
                                                        return;
                                                    case 247:
                                                        if (!bp6Var.C) {
                                                            bp6Var.g(i);
                                                            bp6Var.I = (int) j;
                                                            return;
                                                        }
                                                        return;
                                                    case 251:
                                                        bp6Var.f0 = true;
                                                        return;
                                                    case 16871:
                                                        bp6Var.h(i);
                                                        bp6Var.B.i = (int) j;
                                                        return;
                                                    case 16980:
                                                        if (j != 3) {
                                                            throw p28.a("ContentCompAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17029:
                                                        if (j < 1 || j > 2) {
                                                            throw p28.a("DocTypeReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17143:
                                                        if (j != 1) {
                                                            throw p28.a("EBMLReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18401:
                                                        if (j != 5) {
                                                            throw p28.a("ContentEncAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18408:
                                                        if (j != 1) {
                                                            throw p28.a("AESSettingsCipherMode " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 21420:
                                                        bp6Var.E = j + bp6Var.u;
                                                        return;
                                                    case 21432:
                                                        int i3 = (int) j;
                                                        bp6Var.h(i);
                                                        if (i3 != 0) {
                                                            if (i3 != 1) {
                                                                if (i3 != 3) {
                                                                    if (i3 == 15) {
                                                                        bp6Var.B.z = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                bp6Var.B.z = 1;
                                                                return;
                                                            }
                                                            bp6Var.B.z = 2;
                                                            return;
                                                        }
                                                        bp6Var.B.z = 0;
                                                        return;
                                                    case 21680:
                                                        bp6Var.h(i);
                                                        bp6Var.B.r = (int) j;
                                                        return;
                                                    case 21682:
                                                        bp6Var.h(i);
                                                        bp6Var.B.t = (int) j;
                                                        return;
                                                    case 21690:
                                                        bp6Var.h(i);
                                                        bp6Var.B.s = (int) j;
                                                        return;
                                                    case 21930:
                                                        bp6Var.h(i);
                                                        ap6 ap6Var = bp6Var.B;
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        ap6Var.a0 = z;
                                                        return;
                                                    case 21938:
                                                        bp6Var.h(i);
                                                        bp6Var.B.q = (int) j;
                                                        return;
                                                    case 21998:
                                                        bp6Var.h(i);
                                                        bp6Var.B.h = (int) j;
                                                        return;
                                                    case 22186:
                                                        bp6Var.h(i);
                                                        bp6Var.B.U = j;
                                                        return;
                                                    case 22203:
                                                        bp6Var.h(i);
                                                        bp6Var.B.V = j;
                                                        return;
                                                    case 25188:
                                                        bp6Var.h(i);
                                                        bp6Var.B.R = (int) j;
                                                        return;
                                                    case 30114:
                                                        bp6Var.g0 = j;
                                                        return;
                                                    case 30321:
                                                        bp6Var.h(i);
                                                        int i4 = (int) j;
                                                        if (i4 != 0) {
                                                            if (i4 != 1) {
                                                                if (i4 != 2) {
                                                                    if (i4 == 3) {
                                                                        bp6Var.B.u = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                bp6Var.B.u = 2;
                                                                return;
                                                            }
                                                            bp6Var.B.u = 1;
                                                            return;
                                                        }
                                                        bp6Var.B.u = 0;
                                                        return;
                                                    case 2352003:
                                                        bp6Var.h(i);
                                                        bp6Var.B.g = (int) j;
                                                        return;
                                                    case 2807729:
                                                        bp6Var.v = j;
                                                        return;
                                                    default:
                                                        switch (i) {
                                                            case 21945:
                                                                bp6Var.h(i);
                                                                int i5 = (int) j;
                                                                if (i5 != 1) {
                                                                    if (i5 == 2) {
                                                                        bp6Var.B.C = 1;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                bp6Var.B.C = 2;
                                                                return;
                                                            case 21946:
                                                                bp6Var.h(i);
                                                                int g = en2.g((int) j);
                                                                if (g != -1) {
                                                                    bp6Var.B.B = g;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21947:
                                                                bp6Var.h(i);
                                                                int f = en2.f((int) j);
                                                                if (f != -1) {
                                                                    bp6Var.B.A = f;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21948:
                                                                bp6Var.h(i);
                                                                bp6Var.B.D = (int) j;
                                                                return;
                                                            case 21949:
                                                                bp6Var.h(i);
                                                                bp6Var.B.E = (int) j;
                                                                return;
                                                            default:
                                                                return;
                                                        }
                                                }
                                            }
                                            bp6Var.h(i);
                                            bp6Var.B.e = j;
                                            return;
                                        }
                                        bp6Var.k(i).a = j;
                                        return;
                                    } else if (j != 1) {
                                        throw p28.a("ContentEncodingScope " + j + " not supported", null);
                                    } else {
                                        return;
                                    }
                                } else if (j != 0) {
                                    throw p28.a("ContentEncodingOrder " + j + " not supported", null);
                                } else {
                                    return;
                                }
                            } else if (!bp6Var.C) {
                                bp6Var.g(i);
                                if (bp6Var.J == -1) {
                                    bp6Var.J = j;
                                    return;
                                }
                                return;
                            } else {
                                return;
                            }
                        } else if (!bp6Var.C) {
                            bp6Var.g(i);
                            if (bp6Var.K == -1) {
                                bp6Var.K = j;
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                    bp6Var.k(i).c = j;
                    return;
                }
                bp6Var.k(i).b = j;
                return;
            }
            bp6Var.k(i).e = j;
            return;
        }
        bp6Var.h(i);
        ap6 ap6Var2 = bp6Var.B;
        if (j == 1) {
            z = true;
        }
        ap6Var2.b0 = z;
    }

    public final void N(lk6 lk6Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        xk6 xk6Var = (xk6) this.a;
        boolean z5 = true;
        xk6Var.O = true;
        yk6 yk6Var = xk6Var.h0;
        yk6Var.K = false;
        yk6Var.A1(0, false);
        if (gl.M1()) {
            if (yk6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                z = true;
            } else {
                z = false;
            }
            if (yk6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 28 && yk6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") != 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (i >= 26 && yk6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") != 0) {
                z4 = false;
            } else {
                z4 = true;
            }
            uk6 uk6Var = xk6Var.a;
            if (uk6Var != null && "888".equals(uk6Var.getText())) {
                z = true;
                z2 = true;
                z3 = true;
                z4 = true;
            }
            if (yk6Var.w) {
                yk6Var.r.clear();
                if (!z) {
                    yk6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z2) {
                    yk6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z3) {
                    yk6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z4 && i >= 26) {
                    yk6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!yk6Var.r.isEmpty()) {
                    SharedPreferences e1 = fg7.e1();
                    if (!e1.getBoolean("firstlogin", true) && !yk6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !yk6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            yk6Var.getParentActivity().requestPermissions((String[]) yk6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            ae4.g(e, true);
                            return;
                        }
                    }
                    e1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yk6Var.getParentActivity());
                    alertDialog$Builder.j(ve6.M0(2131751728, "Continue"), null);
                    int i2 = 2131623958;
                    hd hdVar = alertDialog$Builder.a;
                    if (!z && (!z2 || !z3)) {
                        hdVar.U = ve6.M0(2131754259, "AllowReadCallAndLog");
                    } else if (z2 && z3) {
                        hdVar.U = ve6.M0(2131754260, "AllowReadCall");
                        i2 = 2131624067;
                    } else {
                        hdVar.U = ve6.M0(2131754258, "AllowReadCallLog");
                    }
                    int i3 = ctb.L5;
                    alertDialog$Builder.l(i2, 46, ctb.w0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    yk6Var.h = yk6Var.showDialog(hdVar);
                    xk6Var.O = true;
                    return;
                }
            }
            z5 = true;
        }
        wk6 wk6Var = new wk6((byte) 0, this, lk6Var);
        int i4 = lk6.G;
        lk6Var.h.f(z5, z5);
        gl.e3(wk6Var, 400L);
    }

    public final void O(String str, Bitmap bitmap) {
        os osVar = MediaMetadataCompat.d;
        if (osVar.containsKey(str) && ((Integer) osVar.get(str)).intValue() != 2) {
            ue6.j(sw6.o("The ", str, " key cannot be used to put a Bitmap"));
        } else {
            ((Bundle) this.a).putParcelable(str, bitmap);
        }
    }

    @Override
    public final void P() {
        sc8 sc8Var = ((tc8) this.a).a;
        if (sc8Var != null) {
            ((ff8) sc8Var).a.f0.invalidate();
        }
    }

    public final void Q(long j) {
        os osVar = MediaMetadataCompat.d;
        if (osVar.containsKey("android.media.metadata.DURATION") && ((Integer) osVar.get("android.media.metadata.DURATION")).intValue() != 0) {
            ue6.j("The android.media.metadata.DURATION key cannot be used to put a long");
        } else {
            ((Bundle) this.a).putLong("android.media.metadata.DURATION", j);
        }
    }

    public final void R(String str, String str2) {
        os osVar = MediaMetadataCompat.d;
        if (osVar.containsKey(str) && ((Integer) osVar.get(str)).intValue() != 1) {
            ue6.j(sw6.o("The ", str, " key cannot be used to put a String"));
        } else {
            ((Bundle) this.a).putCharSequence(str, str2);
        }
    }

    @Override
    public final void R1(float f, int i) {
        ArrayList arrayList;
        dr8 dr8Var = (dr8) this.a;
        cdb cdbVar = dr8Var.d;
        if (cdbVar != null && (arrayList = cdbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((cdb) dr8Var.d.T.get(i)).W = f;
        }
    }

    public final void S(long j, int i, long j2) {
        bp6 bp6Var = (bp6) this.a;
        bp6Var.q0.getClass();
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
                                                if (i == 183 && !bp6Var.C) {
                                                    bp6Var.g(i);
                                                    bp6Var.I = -1;
                                                    bp6Var.J = -1L;
                                                    bp6Var.K = -1L;
                                                    return;
                                                }
                                                return;
                                            }
                                            ?? obj = new Object();
                                            obj.b = -9223372036854775807L;
                                            obj.c = -9223372036854775807L;
                                            bp6Var.A = obj;
                                            return;
                                        } else if (bp6Var.P != -1 && !bp6Var.S) {
                                            bp6Var.Q = true;
                                            return;
                                        } else {
                                            bp6Var.m();
                                            return;
                                        }
                                    } else if (!bp6Var.C) {
                                        bp6Var.G = true;
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                long j3 = bp6Var.u;
                                if (j3 != -1 && j3 != j) {
                                    throw p28.a("Multiple Segment elements not supported", null);
                                }
                                bp6Var.u = j;
                                bp6Var.t = j2;
                                return;
                            }
                            bp6Var.h(i);
                            bp6Var.B.j = true;
                            return;
                        }
                        bp6Var.D = -1;
                        bp6Var.E = -1L;
                        return;
                    } else if (!bp6Var.C) {
                        bp6Var.g(i);
                        bp6Var.H = -9223372036854775807L;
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
                bp6Var.B = obj2;
                obj2.a = bp6Var.y;
                return;
            }
            bp6Var.f0 = false;
            bp6Var.g0 = 0L;
            return;
        }
        bp6Var.k(i).h = null;
        bp6Var.k(i).i = null;
    }

    @Override
    public final void S1(float f) {
        cdb cdbVar = ((dr8) this.a).d;
        if (cdbVar == null) {
            return;
        }
        cdbVar.a0 = f;
        cdbVar.j = true;
    }

    public final void T(int i, String str) {
        bp6 bp6Var = (bp6) this.a;
        if (i != 133) {
            if (i != 134) {
                if (i != 17026) {
                    if (i != 17276) {
                        if (i != 21358) {
                            if (i != 2274716) {
                                return;
                            }
                            bp6Var.h(i);
                            bp6Var.B.c0 = str;
                            return;
                        }
                        bp6Var.h(i);
                        bp6Var.B.b = str;
                        return;
                    }
                    bp6Var.k(i).i = str;
                    return;
                } else if (!"webm".equals(str) && !"matroska".equals(str)) {
                    throw p28.a("DocType " + str + " not supported", null);
                } else {
                    bp6Var.y = str.equals("webm");
                    return;
                }
            }
            bp6Var.h(i);
            bp6Var.B.c = str;
            return;
        }
        bp6Var.k(i).h = str;
    }

    @Override
    public final void V() {
        dr8 dr8Var = (dr8) this.a;
        dr8Var.s(null, null, true);
        ugb ugbVar = ((jgb) dr8Var).D0;
        jgb jgbVar = ugbVar.Y0;
        if (jgbVar != null) {
            jgbVar.s(null, null, true);
        }
        yfb yfbVar = ugbVar.w1;
        if (yfbVar != null) {
            yfbVar.n0();
        }
        kgb kgbVar = ugbVar.d1;
        if (kgbVar != null) {
            kgbVar.setHasRoundVideo(false);
        }
        cdb cdbVar = ugbVar.L1;
        if (cdbVar != null) {
            File file = cdbVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                cdbVar = ugbVar.L1;
                cdbVar.o0 = null;
            }
            if (cdbVar.p0 != null) {
                try {
                    new File(ugbVar.L1.p0).delete();
                } catch (Exception unused2) {
                }
                ugbVar.L1.p0 = null;
            }
        }
    }

    @Override
    public final void V1() {
        ((dr8) this.a).p(null);
    }

    @Override
    public final void X(boolean z, float f) {
        dr8 dr8Var = (dr8) this.a;
        cdb cdbVar = dr8Var.d;
        if (cdbVar != null) {
            cdbVar.Z = f;
            cdbVar.j = true;
            okc okcVar = dr8Var.e;
            if (okcVar != null && okcVar.U() != -9223372036854775807L) {
                dr8Var.m(f * ((float) dr8Var.e.U()));
            }
        }
    }

    @Override
    public final void a0(boolean z) {
        ((tc8) this.a).c.setAspectLock(z);
    }

    @Override
    public final boolean a1(float f, float f2) {
        om6 om6Var = (om6) this.a;
        View view = null;
        om6Var.P = null;
        int childCount = om6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = om6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        if (view != null && !om6Var.Q.contains(view)) {
            return true;
        }
        return false;
    }

    @Override
    public final void b() {
        be8 be8Var = (be8) this.a;
        be8Var.a.b0();
        be8Var.b.b0();
    }

    @Override
    public final boolean b2() {
        return true;
    }

    @Override
    public final void c(l21 l21Var, v11 v11Var, gs0 gs0Var, w52 w52Var) {
        ((ki8) this.a).g(true, v11Var, gs0Var, w52Var);
    }

    @Override
    public final void c0(a87 a87Var) {
        ((ehb) ((xa8) this.a).G1).f(false);
    }

    @Override
    public final boolean c1(View view, float f, float f2) {
        om6 om6Var = (om6) this.a;
        om6.n(view, f, f2);
        gl.r(om6Var.I);
        om6.k(om6Var);
        om6Var.m(true, false, f);
        om6Var.invalidate();
        om6Var.R.a(true, true);
        return true;
    }

    @Override
    public final void c2(float f) {
        dr8 dr8Var = (dr8) this.a;
        cdb cdbVar = dr8Var.d;
        if (cdbVar == null) {
            return;
        }
        cdbVar.t0 = f;
        cdbVar.j = true;
        dr8Var.y(true);
    }

    @Override
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.a;
        if (contentProviderClient != null) {
            contentProviderClient.release();
        }
    }

    @Override
    public final void d(ArrayList arrayList) {
        ((zq5) this.a).e(arrayList, false);
    }

    @Override
    public final void e2(int i, long j) {
        ArrayList arrayList;
        dr8 dr8Var = (dr8) this.a;
        cdb cdbVar = dr8Var.d;
        if (cdbVar != null && (arrayList = cdbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((cdb) dr8Var.d.T.get(i)).X = j;
        }
    }

    @Override
    public final void f(int i) {
        nm2 nm2Var = ((dr8) this.a).F;
        if (nm2Var != null) {
            ArrayList arrayList = nm2Var.h;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                mm2 mm2Var = (mm2) obj;
                if (mm2Var.a == i) {
                    mm2Var.b.e(true, 1.0f);
                    nm2Var.invalidate();
                    return;
                }
            }
        }
    }

    @Override
    public final boolean f0() {
        return false;
    }

    @Override
    public final void f1(long j) {
        dr8 dr8Var = (dr8) this.a;
        cdb cdbVar = dr8Var.d;
        if (cdbVar == null) {
            return;
        }
        cdbVar.r0 = j;
        cdbVar.j = true;
        dr8Var.y(true);
    }

    @Override
    public final ByteBuffer g() {
        ur6 ur6Var = (ur6) this.a;
        ur6Var.p.c();
        return (ByteBuffer) ur6Var.p.f;
    }

    @Override
    public final float get() {
        tg8 tg8Var = (tg8) this.a;
        h11 currentBrush = tg8Var.M0.getCurrentBrush();
        int i = tg8Var.F1;
        if (currentBrush == null) {
            return jb8.e(i).i;
        }
        return jb8.e(i).f(String.valueOf(h11.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override
    public final float getBlurAngle() {
        return ((ur6) this.a).t;
    }

    @Override
    public final float getBlurExcludeBlurSize() {
        return ((ur6) this.a).s;
    }

    @Override
    public final PointF getBlurExcludePoint() {
        return ((ur6) this.a).r;
    }

    @Override
    public final float getBlurExcludeSize() {
        return ((ur6) this.a).q;
    }

    @Override
    public final int getBlurType() {
        return ((ur6) this.a).n;
    }

    @Override
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override
    public final float getContrastValue() {
        return m00.B(((ur6) this.a).d, 100.0f, 0.3f, 1.0f);
    }

    @Override
    public final float getEnhanceValue() {
        return ((ur6) this.a).a / 100.0f;
    }

    @Override
    public final float getExposureValue() {
        return ((ur6) this.a).c / 100.0f;
    }

    @Override
    public final float getFadeValue() {
        return ((ur6) this.a).g / 100.0f;
    }

    @Override
    public final float getGrainValue() {
        return (((ur6) this.a).m / 100.0f) * 0.04f;
    }

    @Override
    public final float getHighlightsValue() {
        return m00.z(((ur6) this.a).j, 0.75f, 100.0f, 100.0f);
    }

    @Override
    public final long getLongPressDuration() {
        return (ViewConfiguration.getLongPressTimeout() * 750) / 1000;
    }

    @Override
    public final float getSaturationValue() {
        float f = ((ur6) this.a).f / 100.0f;
        if (f > 0.0f) {
            f *= 1.05f;
        }
        return f + 1.0f;
    }

    @Override
    public final float getShadowsValue() {
        return m00.z(((ur6) this.a).k, 0.55f, 100.0f, 100.0f);
    }

    @Override
    public final float getSharpenValue() {
        return m00.B(((ur6) this.a).o, 100.0f, 0.6f, 0.11f);
    }

    @Override
    public final float getSoftenSkinValue() {
        return ((ur6) this.a).b / 100.0f;
    }

    @Override
    public final int getTintHighlightsColor() {
        return ((ur6) this.a).i;
    }

    @Override
    public final float getTintHighlightsIntensityValue() {
        if (((ur6) this.a).i == 0) {
            return 0.0f;
        }
        return 0.5f;
    }

    @Override
    public final int getTintShadowsColor() {
        return ((ur6) this.a).h;
    }

    @Override
    public final float getTintShadowsIntensityValue() {
        if (((ur6) this.a).h == 0) {
            return 0.0f;
        }
        return 0.5f;
    }

    @Override
    public final float getVignetteValue() {
        return ((ur6) this.a).l / 100.0f;
    }

    @Override
    public final float getWarmthValue() {
        return ((ur6) this.a).e / 100.0f;
    }

    @Override
    public final void h() {
        yfb yfbVar = (yfb) this.a;
        yfbVar.C0(null, true);
        if (yfbVar.C0) {
            ugb ugbVar = yfbVar.u2;
            ugbVar.d1.f.l();
            ugbVar.l0(-1, false, true);
            yfbVar.C0 = false;
        }
        yfbVar.N0(false);
    }

    @Override
    public final void h1(boolean z) {
        iu9 iu9Var;
        ugb ugbVar = ((jgb) ((dr8) this.a)).D0;
        yfb yfbVar = ugbVar.w1;
        if (yfbVar != null) {
            iu9 iu9Var2 = null;
            if (!z) {
                if (yfbVar.getSelectedEntity() instanceof iu9) {
                    ugbVar.w1.C0(null, true);
                }
            } else if (!(yfbVar.getSelectedEntity() instanceof iu9)) {
                g18 g18Var = ugbVar.w1.H0;
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 < g18Var.getChildCount()) {
                        View childAt = g18Var.getChildAt(i2);
                        if (childAt instanceof iu9) {
                            iu9Var = (iu9) childAt;
                            break;
                        }
                        i2++;
                    } else {
                        iu9Var = null;
                        break;
                    }
                }
                if (iu9Var != null) {
                    yfb yfbVar2 = ugbVar.w1;
                    g18 g18Var2 = yfbVar2.H0;
                    while (true) {
                        if (i >= g18Var2.getChildCount()) {
                            break;
                        }
                        View childAt2 = g18Var2.getChildAt(i);
                        if (childAt2 instanceof iu9) {
                            iu9Var2 = (iu9) childAt2;
                            break;
                        }
                        i++;
                    }
                    yfbVar2.C0(iu9Var2, true);
                }
            }
        }
    }

    @Override
    public final void i(View view, float f, float f2) {
        om6 om6Var = (om6) this.a;
        om6.n(view, f, f2);
        om6Var.m(false, true, f);
        gl.e3(om6Var.I, 450L);
        View view2 = om6Var.P;
        if (view2 != null) {
            view2.performClick();
        }
        om6Var.P = null;
        om6Var.invalidate();
        om6Var.R.a(false, true);
    }

    @Override
    public final void invalidate() {
        ((PhotoViewer) this.a).f0.invalidate();
    }

    @Override
    public final int j0() {
        return 0;
    }

    @Override
    public final void k(Object obj) {
        q9 q9Var = (q9) obj;
        js4 js4Var = (js4) this.a;
        fs4 fs4Var = (fs4) js4Var.F.pollLast();
        if (fs4Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = fs4Var.a;
        int i = fs4Var.b;
        gr4 n = js4Var.c.n(str);
        if (n == null) {
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
            return;
        }
        n.x(i, q9Var.a, q9Var.b);
    }

    @Override
    public final void k2(long j) {
        dr8 dr8Var = (dr8) this.a;
        cdb cdbVar = dr8Var.d;
        if (cdbVar == null) {
            return;
        }
        cdbVar.D = j;
        cdbVar.j = true;
        dr8Var.w(true);
    }

    @Override
    public final void l(kz2 kz2Var) {
        ep7 ep7Var = (ep7) this.a;
        ep7Var.t1 = true;
        String str = kz2Var.c;
        ep7Var.D1.setText(str);
        ep7Var.B0(str, kz2Var);
        ep7Var.t1 = false;
        gl.e3(new gg7(this, (byte) 7), 300L);
        ep7Var.F1.requestFocus();
        dp7 dp7Var = ep7Var.F1;
        dp7Var.setSelection(dp7Var.length());
    }

    @Override
    public final void m() {
        ((tt7) this.a).a();
    }

    @Override
    public final void n(boolean z, float f) {
        String a0;
        sb6 sb6Var = (sb6) this.a;
        ub6 ub6Var = sb6Var.E;
        int round = Math.round(f * 100.0f);
        if (round != mb6.c()) {
            mb6.g = aze.b(round, 0, 100);
            mb6.k();
            mb6.d(false);
            ub6Var.c0();
            ArrayList arrayList = ub6Var.s;
            if (arrayList.isEmpty()) {
                ub6Var.b0();
            } else if (arrayList.size() >= 2) {
                if (mb6.c() <= 0) {
                    a0 = ve6.M0(2131748617, null);
                } else if (mb6.c() >= 100) {
                    a0 = ve6.M0(2131748616, null);
                } else {
                    a0 = ve6.a0(null, null, 2131748618, String.format("%d%%", Integer.valueOf(mb6.c())));
                }
                arrayList.set(1, new ob6(2, 0, 0, 0, a0));
                ub6Var.d.g(1);
            }
            if (round <= 0 || round >= 100) {
                try {
                    sb6Var.performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override
    public final void n0(float f) {
        dr8 dr8Var = (dr8) this.a;
        cdb cdbVar = dr8Var.d;
        if (cdbVar == null) {
            return;
        }
        cdbVar.s0 = f;
        cdbVar.j = true;
        dr8Var.y(true);
    }

    @Override
    public final void o(a87 a87Var) {
        ((ehb) ((xa8) this.a).G1).f(true);
    }

    @Override
    public final void onFirstFrameRendered() {
        hq6 hq6Var = (hq6) this.a;
        Surface surface = hq6Var.v1;
        if (surface != null) {
            hq6Var.c1.q(surface);
            hq6Var.y1 = true;
        }
    }

    @Override
    public final void p() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ((zq5) this.a).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void q() {
        hq6 hq6Var = (hq6) this.a;
        if (hq6Var.v1 != null) {
            hq6Var.Y0(0, 1);
        }
    }

    @Override
    public final void r(View view, float f, float f2) {
        om6 om6Var = (om6) this.a;
        om6.n(view, f, f2);
        om6Var.m(false, true, f);
        gl.e3(om6Var.I, 450L);
        om6Var.P = null;
        om6Var.invalidate();
        om6Var.R.a(false, true);
    }

    @Override
    public final void r0(boolean z) {
        sc8 sc8Var = ((tc8) this.a).a;
        if (sc8Var != null) {
            ((ff8) sc8Var).b(z);
        }
    }

    @Override
    public final void s(float f) {
        dr8 dr8Var = (dr8) this.a;
        cdb cdbVar = dr8Var.d;
        if (cdbVar == null) {
            return;
        }
        cdbVar.u0 = f;
        cdbVar.j = true;
        dr8Var.b();
    }

    @Override
    public final void s1(float f, int i) {
        ArrayList arrayList;
        dr8 dr8Var = (dr8) this.a;
        cdb cdbVar = dr8Var.d;
        if (cdbVar != null && (arrayList = cdbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((cdb) dr8Var.d.T.get(i)).V = f;
        }
    }

    @Override
    public final void t() {
        d84 d84Var = ((hq6) this.a).Y;
        if (d84Var != null) {
            d84Var.a();
        }
    }

    @Override
    public final void u(String str) {
        ((be8) this.a).l0(str);
    }

    @Override
    public final void v(l21 l21Var, v11 v11Var, w11 w11Var, fw fwVar) {
        ((ki8) this.a).g(false, v11Var, w11Var, fwVar);
    }

    @Override
    public final void v1(float f) {
        dr8 dr8Var = (dr8) this.a;
        cdb cdbVar = dr8Var.d;
        if (cdbVar == null) {
            return;
        }
        cdbVar.F = f;
        cdbVar.j = true;
        dr8Var.w(true);
    }

    @Override
    public final void w0(boolean z) {
        dr8 dr8Var = (dr8) this.a;
        if (dr8Var.i()) {
            dr8Var.F.getClass();
        }
        dr8Var.x(-4, z);
    }

    @Override
    public final void x0() {
        sc8 sc8Var = ((tc8) this.a).a;
        if (sc8Var != null) {
            PhotoViewer photoViewer = ((ff8) sc8Var).a;
            if (photoViewer.d2 == 1) {
                photoViewer.H2 = true;
                photoViewer.B2();
            }
        }
    }

    @Override
    public final void y(float f) {
        dr8 dr8Var = (dr8) this.a;
        cdb cdbVar = dr8Var.d;
        if (cdbVar == null) {
            return;
        }
        cdbVar.G = f;
        cdbVar.j = true;
        dr8Var.b();
    }

    @Override
    public final boolean z() {
        return false;
    }

    public tq3(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this.a = new GestureDetector(context, onGestureListener, null);
    }

    public tq3() {
        this.a = new Bundle();
    }

    public tq3(Object obj) {
        this.a = obj;
    }

    @Override
    public final void q0() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void y0() {
    }

    @Override
    public final void a(klc klcVar) {
    }

    @Override
    public final void e(cu7 cu7Var) {
    }

    @Override
    public final void I(float f, float f2) {
    }

    @Override
    public final void j(float f, float f2) {
    }

    @Override
    public final Object mo15get() {
        return new f64((n19) ((fo3) this.a).b);
    }
}
