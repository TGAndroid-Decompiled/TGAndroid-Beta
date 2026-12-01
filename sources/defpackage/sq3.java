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
public final class sq3 implements i19, sh4, gv7, qp4, r9, vm5, via, bc8, k18, k3a, ek2, elc, nz2, nz8, g54, li8, g53, pd8, rjc, k21, exb {
    public Object a;

    public sq3(MediaMetadataCompat mediaMetadataCompat) {
        Bundle bundle = new Bundle(mediaMetadataCompat.a);
        this.a = bundle;
        u07.E(bundle);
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
        ar8 ar8Var = (ar8) this.a;
        if (!z) {
            ar8Var.m(j);
            return;
        }
        lkc lkcVar = ar8Var.e;
        if (lkcVar != null) {
            lkcVar.p0(j, true);
        } else if (ar8Var.i()) {
            ar8Var.F.m(j, true);
        } else {
            lkc lkcVar2 = ar8Var.E;
            if (lkcVar2 != null) {
                lkcVar2.p0(j, false);
            }
        }
    }

    @Override
    public final void C0(java.lang.Object r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sq3.C0(java.lang.Object):void");
    }

    @Override
    public final boolean D() {
        return !((tr6) this.a).p.r();
    }

    @Override
    public final o54 E() {
        return ((vfb) this.a).z0;
    }

    @Override
    public final void E0(float f, int i) {
        ArrayList arrayList;
        ar8 ar8Var = (ar8) this.a;
        zcb zcbVar = ar8Var.d;
        if (zcbVar != null && (arrayList = zcbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((zcb) ar8Var.d.T.get(i)).P = f;
        }
    }

    @Override
    public final void F(float f) {
        qg8 qg8Var = (qg8) this.a;
        gb8.e(qg8Var.F1).k(String.valueOf(h11.a.indexOf(qg8Var.M0.getCurrentBrush())), f);
        hlb hlbVar = qg8Var.A1;
        hlbVar.c = f;
        qg8Var.u0(hlbVar, null);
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
        nm6 nm6Var = (nm6) this.a;
        nm6.n(view, f, f2);
        nm6Var.m(false, false, f);
        nm6Var.invalidate();
    }

    public final void H(int r23, int r24, defpackage.ic3 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sq3.H(int, int, ic3):void");
    }

    @Override
    public final void H1(float f) {
        ar8 ar8Var = (ar8) this.a;
        zcb zcbVar = ar8Var.d;
        if (zcbVar == null) {
            return;
        }
        zcbVar.E = f;
        zcbVar.j = true;
        ar8Var.w(true);
    }

    public final k35 J() {
        r26 r26Var = (r26) this.a;
        t1f.j("no included points", !Double.isNaN(r26Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(r26Var.b, r26Var.d), new LatLng(r26Var.c, r26Var.e));
        ?? obj = new Object();
        obj.a = latLngBounds;
        return obj;
    }

    public final StringBuilder K() {
        y1 y1Var = (y1) this.a;
        if (y1Var instanceof g28) {
            StringBuilder sb = ((g28) y1Var).b.b;
            if (sb.length() != 0) {
                return sb;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void K0(float f) {
        ar8 ar8Var = (ar8) this.a;
        zcb zcbVar = ar8Var.d;
        if (zcbVar == null) {
            return;
        }
        zcbVar.P = f;
        ar8Var.b();
    }

    public final sq3 L(an5 an5Var) {
        r26 r26Var = (r26) this.a;
        LatLng latLng = new LatLng(an5Var.a, an5Var.b);
        r26Var.getClass();
        double d = r26Var.b;
        double d2 = latLng.a;
        r26Var.b = Math.min(d, d2);
        r26Var.c = Math.max(r26Var.c, d2);
        boolean isNaN = Double.isNaN(r26Var.d);
        double d3 = latLng.b;
        if (isNaN) {
            r26Var.d = d3;
            r26Var.e = d3;
            return this;
        }
        double d4 = r26Var.d;
        double d5 = r26Var.e;
        if (d4 > d5 ? !(d4 <= d3 || d3 <= d5) : !(d4 <= d3 && d3 <= d5)) {
            if (((d4 - d3) + 360.0d) % 360.0d < ((d3 - d5) + 360.0d) % 360.0d) {
                r26Var.d = d3;
                return this;
            }
            r26Var.e = d3;
        }
        return this;
    }

    public final void M(int i, long j) {
        ap6 ap6Var = (ap6) this.a;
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
                                                                        ap6Var.h(i);
                                                                        ap6Var.B.f = -1;
                                                                        return;
                                                                    }
                                                                    ap6Var.h(i);
                                                                    ap6Var.B.f = 5;
                                                                    return;
                                                                }
                                                                ap6Var.h(i);
                                                                ap6Var.B.f = 3;
                                                                return;
                                                            }
                                                            ap6Var.h(i);
                                                            ap6Var.B.f = 1;
                                                            return;
                                                        }
                                                        ap6Var.h(i);
                                                        ap6Var.B.f = 2;
                                                        return;
                                                    case 152:
                                                        wo6 k = ap6Var.k(i);
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        k.d = z;
                                                        return;
                                                    case 155:
                                                        ap6Var.X = ap6Var.p(j);
                                                        return;
                                                    case 159:
                                                        ap6Var.h(i);
                                                        ap6Var.B.Q = (int) j;
                                                        return;
                                                    case 176:
                                                        ap6Var.h(i);
                                                        ap6Var.B.o = (int) j;
                                                        return;
                                                    case 179:
                                                        if (!ap6Var.C) {
                                                            ap6Var.g(i);
                                                            ap6Var.H = ap6Var.p(j);
                                                            return;
                                                        }
                                                        return;
                                                    case 186:
                                                        ap6Var.h(i);
                                                        ap6Var.B.p = (int) j;
                                                        return;
                                                    case 215:
                                                        ap6Var.h(i);
                                                        ap6Var.B.d = (int) j;
                                                        return;
                                                    case 231:
                                                        ap6Var.T = ap6Var.p(j);
                                                        return;
                                                    case 238:
                                                        ap6Var.e0 = (int) j;
                                                        return;
                                                    case 247:
                                                        if (!ap6Var.C) {
                                                            ap6Var.g(i);
                                                            ap6Var.I = (int) j;
                                                            return;
                                                        }
                                                        return;
                                                    case 251:
                                                        ap6Var.f0 = true;
                                                        return;
                                                    case 16871:
                                                        ap6Var.h(i);
                                                        ap6Var.B.i = (int) j;
                                                        return;
                                                    case 16980:
                                                        if (j != 3) {
                                                            throw m28.a("ContentCompAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17029:
                                                        if (j < 1 || j > 2) {
                                                            throw m28.a("DocTypeReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17143:
                                                        if (j != 1) {
                                                            throw m28.a("EBMLReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18401:
                                                        if (j != 5) {
                                                            throw m28.a("ContentEncAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18408:
                                                        if (j != 1) {
                                                            throw m28.a("AESSettingsCipherMode " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 21420:
                                                        ap6Var.E = j + ap6Var.u;
                                                        return;
                                                    case 21432:
                                                        int i3 = (int) j;
                                                        ap6Var.h(i);
                                                        if (i3 != 0) {
                                                            if (i3 != 1) {
                                                                if (i3 != 3) {
                                                                    if (i3 == 15) {
                                                                        ap6Var.B.z = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                ap6Var.B.z = 1;
                                                                return;
                                                            }
                                                            ap6Var.B.z = 2;
                                                            return;
                                                        }
                                                        ap6Var.B.z = 0;
                                                        return;
                                                    case 21680:
                                                        ap6Var.h(i);
                                                        ap6Var.B.r = (int) j;
                                                        return;
                                                    case 21682:
                                                        ap6Var.h(i);
                                                        ap6Var.B.t = (int) j;
                                                        return;
                                                    case 21690:
                                                        ap6Var.h(i);
                                                        ap6Var.B.s = (int) j;
                                                        return;
                                                    case 21930:
                                                        ap6Var.h(i);
                                                        zo6 zo6Var = ap6Var.B;
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        zo6Var.a0 = z;
                                                        return;
                                                    case 21938:
                                                        ap6Var.h(i);
                                                        ap6Var.B.q = (int) j;
                                                        return;
                                                    case 21998:
                                                        ap6Var.h(i);
                                                        ap6Var.B.h = (int) j;
                                                        return;
                                                    case 22186:
                                                        ap6Var.h(i);
                                                        ap6Var.B.U = j;
                                                        return;
                                                    case 22203:
                                                        ap6Var.h(i);
                                                        ap6Var.B.V = j;
                                                        return;
                                                    case 25188:
                                                        ap6Var.h(i);
                                                        ap6Var.B.R = (int) j;
                                                        return;
                                                    case 30114:
                                                        ap6Var.g0 = j;
                                                        return;
                                                    case 30321:
                                                        ap6Var.h(i);
                                                        int i4 = (int) j;
                                                        if (i4 != 0) {
                                                            if (i4 != 1) {
                                                                if (i4 != 2) {
                                                                    if (i4 == 3) {
                                                                        ap6Var.B.u = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                ap6Var.B.u = 2;
                                                                return;
                                                            }
                                                            ap6Var.B.u = 1;
                                                            return;
                                                        }
                                                        ap6Var.B.u = 0;
                                                        return;
                                                    case 2352003:
                                                        ap6Var.h(i);
                                                        ap6Var.B.g = (int) j;
                                                        return;
                                                    case 2807729:
                                                        ap6Var.v = j;
                                                        return;
                                                    default:
                                                        switch (i) {
                                                            case 21945:
                                                                ap6Var.h(i);
                                                                int i5 = (int) j;
                                                                if (i5 != 1) {
                                                                    if (i5 == 2) {
                                                                        ap6Var.B.C = 1;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                ap6Var.B.C = 2;
                                                                return;
                                                            case 21946:
                                                                ap6Var.h(i);
                                                                int g = en2.g((int) j);
                                                                if (g != -1) {
                                                                    ap6Var.B.B = g;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21947:
                                                                ap6Var.h(i);
                                                                int f = en2.f((int) j);
                                                                if (f != -1) {
                                                                    ap6Var.B.A = f;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21948:
                                                                ap6Var.h(i);
                                                                ap6Var.B.D = (int) j;
                                                                return;
                                                            case 21949:
                                                                ap6Var.h(i);
                                                                ap6Var.B.E = (int) j;
                                                                return;
                                                            default:
                                                                return;
                                                        }
                                                }
                                            }
                                            ap6Var.h(i);
                                            ap6Var.B.e = j;
                                            return;
                                        }
                                        ap6Var.k(i).a = j;
                                        return;
                                    } else if (j != 1) {
                                        throw m28.a("ContentEncodingScope " + j + " not supported", null);
                                    } else {
                                        return;
                                    }
                                } else if (j != 0) {
                                    throw m28.a("ContentEncodingOrder " + j + " not supported", null);
                                } else {
                                    return;
                                }
                            } else if (!ap6Var.C) {
                                ap6Var.g(i);
                                if (ap6Var.J == -1) {
                                    ap6Var.J = j;
                                    return;
                                }
                                return;
                            } else {
                                return;
                            }
                        } else if (!ap6Var.C) {
                            ap6Var.g(i);
                            if (ap6Var.K == -1) {
                                ap6Var.K = j;
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                    ap6Var.k(i).c = j;
                    return;
                }
                ap6Var.k(i).b = j;
                return;
            }
            ap6Var.k(i).e = j;
            return;
        }
        ap6Var.h(i);
        zo6 zo6Var2 = ap6Var.B;
        if (j == 1) {
            z = true;
        }
        zo6Var2.b0 = z;
    }

    public final void N(kk6 kk6Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        wk6 wk6Var = (wk6) this.a;
        boolean z5 = true;
        wk6Var.O = true;
        xk6 xk6Var = wk6Var.h0;
        xk6Var.K = false;
        xk6Var.A1(0, false);
        if (gl.M1()) {
            if (xk6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                z = true;
            } else {
                z = false;
            }
            if (xk6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 28 && xk6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") != 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (i >= 26 && xk6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") != 0) {
                z4 = false;
            } else {
                z4 = true;
            }
            tk6 tk6Var = wk6Var.a;
            if (tk6Var != null && "888".equals(tk6Var.getText())) {
                z = true;
                z2 = true;
                z3 = true;
                z4 = true;
            }
            if (xk6Var.w) {
                xk6Var.r.clear();
                if (!z) {
                    xk6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z2) {
                    xk6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z3) {
                    xk6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z4 && i >= 26) {
                    xk6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!xk6Var.r.isEmpty()) {
                    SharedPreferences e1 = fg7.e1();
                    if (!e1.getBoolean("firstlogin", true) && !xk6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !xk6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            xk6Var.getParentActivity().requestPermissions((String[]) xk6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            zd4.g(e, true);
                            return;
                        }
                    }
                    e1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xk6Var.getParentActivity());
                    alertDialog$Builder.j(ue6.M0(2131751728, "Continue"), null);
                    int i2 = 2131623958;
                    hd hdVar = alertDialog$Builder.a;
                    if (!z && (!z2 || !z3)) {
                        hdVar.U = ue6.M0(2131754259, "AllowReadCallAndLog");
                    } else if (z2 && z3) {
                        hdVar.U = ue6.M0(2131754260, "AllowReadCall");
                        i2 = 2131624067;
                    } else {
                        hdVar.U = ue6.M0(2131754258, "AllowReadCallLog");
                    }
                    int i3 = zsb.L5;
                    alertDialog$Builder.l(i2, 46, zsb.w0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    xk6Var.h = xk6Var.showDialog(hdVar);
                    wk6Var.O = true;
                    return;
                }
            }
            z5 = true;
        }
        vk6 vk6Var = new vk6((byte) 0, this, kk6Var);
        int i4 = kk6.G;
        kk6Var.h.f(z5, z5);
        gl.e3(vk6Var, 400L);
    }

    public final void O(String str, Bitmap bitmap) {
        os osVar = MediaMetadataCompat.d;
        if (osVar.containsKey(str) && ((Integer) osVar.get(str)).intValue() != 2) {
            te6.j(rw6.o("The ", str, " key cannot be used to put a Bitmap"));
        } else {
            ((Bundle) this.a).putParcelable(str, bitmap);
        }
    }

    @Override
    public final void P() {
        pc8 pc8Var = ((qc8) this.a).a;
        if (pc8Var != null) {
            ((cf8) pc8Var).a.f0.invalidate();
        }
    }

    public final void Q(long j) {
        os osVar = MediaMetadataCompat.d;
        if (osVar.containsKey("android.media.metadata.DURATION") && ((Integer) osVar.get("android.media.metadata.DURATION")).intValue() != 0) {
            te6.j("The android.media.metadata.DURATION key cannot be used to put a long");
        } else {
            ((Bundle) this.a).putLong("android.media.metadata.DURATION", j);
        }
    }

    public final void R(String str, String str2) {
        os osVar = MediaMetadataCompat.d;
        if (osVar.containsKey(str) && ((Integer) osVar.get(str)).intValue() != 1) {
            te6.j(rw6.o("The ", str, " key cannot be used to put a String"));
        } else {
            ((Bundle) this.a).putCharSequence(str, str2);
        }
    }

    @Override
    public final void R1(float f, int i) {
        ArrayList arrayList;
        ar8 ar8Var = (ar8) this.a;
        zcb zcbVar = ar8Var.d;
        if (zcbVar != null && (arrayList = zcbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((zcb) ar8Var.d.T.get(i)).W = f;
        }
    }

    public final void S(long j, int i, long j2) {
        ap6 ap6Var = (ap6) this.a;
        ap6Var.q0.getClass();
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
                                                if (i == 183 && !ap6Var.C) {
                                                    ap6Var.g(i);
                                                    ap6Var.I = -1;
                                                    ap6Var.J = -1L;
                                                    ap6Var.K = -1L;
                                                    return;
                                                }
                                                return;
                                            }
                                            ?? obj = new Object();
                                            obj.b = -9223372036854775807L;
                                            obj.c = -9223372036854775807L;
                                            ap6Var.A = obj;
                                            return;
                                        } else if (ap6Var.P != -1 && !ap6Var.S) {
                                            ap6Var.Q = true;
                                            return;
                                        } else {
                                            ap6Var.m();
                                            return;
                                        }
                                    } else if (!ap6Var.C) {
                                        ap6Var.G = true;
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                long j3 = ap6Var.u;
                                if (j3 != -1 && j3 != j) {
                                    throw m28.a("Multiple Segment elements not supported", null);
                                }
                                ap6Var.u = j;
                                ap6Var.t = j2;
                                return;
                            }
                            ap6Var.h(i);
                            ap6Var.B.j = true;
                            return;
                        }
                        ap6Var.D = -1;
                        ap6Var.E = -1L;
                        return;
                    } else if (!ap6Var.C) {
                        ap6Var.g(i);
                        ap6Var.H = -9223372036854775807L;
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
                ap6Var.B = obj2;
                obj2.a = ap6Var.y;
                return;
            }
            ap6Var.f0 = false;
            ap6Var.g0 = 0L;
            return;
        }
        ap6Var.k(i).h = null;
        ap6Var.k(i).i = null;
    }

    @Override
    public final void S1(float f) {
        zcb zcbVar = ((ar8) this.a).d;
        if (zcbVar == null) {
            return;
        }
        zcbVar.a0 = f;
        zcbVar.j = true;
    }

    public final void T(int i, String str) {
        ap6 ap6Var = (ap6) this.a;
        if (i != 133) {
            if (i != 134) {
                if (i != 17026) {
                    if (i != 17276) {
                        if (i != 21358) {
                            if (i != 2274716) {
                                return;
                            }
                            ap6Var.h(i);
                            ap6Var.B.c0 = str;
                            return;
                        }
                        ap6Var.h(i);
                        ap6Var.B.b = str;
                        return;
                    }
                    ap6Var.k(i).i = str;
                    return;
                } else if (!"webm".equals(str) && !"matroska".equals(str)) {
                    throw m28.a("DocType " + str + " not supported", null);
                } else {
                    ap6Var.y = str.equals("webm");
                    return;
                }
            }
            ap6Var.h(i);
            ap6Var.B.c = str;
            return;
        }
        ap6Var.k(i).h = str;
    }

    @Override
    public final void V() {
        ar8 ar8Var = (ar8) this.a;
        ar8Var.s(null, null, true);
        rgb rgbVar = ((ggb) ar8Var).D0;
        ggb ggbVar = rgbVar.Y0;
        if (ggbVar != null) {
            ggbVar.s(null, null, true);
        }
        vfb vfbVar = rgbVar.w1;
        if (vfbVar != null) {
            vfbVar.n0();
        }
        hgb hgbVar = rgbVar.d1;
        if (hgbVar != null) {
            hgbVar.setHasRoundVideo(false);
        }
        zcb zcbVar = rgbVar.L1;
        if (zcbVar != null) {
            File file = zcbVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                zcbVar = rgbVar.L1;
                zcbVar.o0 = null;
            }
            if (zcbVar.p0 != null) {
                try {
                    new File(rgbVar.L1.p0).delete();
                } catch (Exception unused2) {
                }
                rgbVar.L1.p0 = null;
            }
        }
    }

    @Override
    public final void V1() {
        ((ar8) this.a).p(null);
    }

    @Override
    public final void X(boolean z, float f) {
        ar8 ar8Var = (ar8) this.a;
        zcb zcbVar = ar8Var.d;
        if (zcbVar != null) {
            zcbVar.Z = f;
            zcbVar.j = true;
            lkc lkcVar = ar8Var.e;
            if (lkcVar != null && lkcVar.U() != -9223372036854775807L) {
                ar8Var.m(f * ((float) ar8Var.e.U()));
            }
        }
    }

    @Override
    public final void a0(boolean z) {
        ((qc8) this.a).c.setAspectLock(z);
    }

    @Override
    public final boolean a1(float f, float f2) {
        nm6 nm6Var = (nm6) this.a;
        View view = null;
        nm6Var.P = null;
        int childCount = nm6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = nm6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        if (view != null && !nm6Var.Q.contains(view)) {
            return true;
        }
        return false;
    }

    @Override
    public final void b() {
        yd8 yd8Var = (yd8) this.a;
        yd8Var.a.b0();
        yd8Var.b.b0();
    }

    @Override
    public final boolean b2() {
        return true;
    }

    @Override
    public final void c(l21 l21Var, v11 v11Var, gs0 gs0Var, w52 w52Var) {
        ((hi8) this.a).g(true, v11Var, gs0Var, w52Var);
    }

    @Override
    public final void c0(z77 z77Var) {
        ((bhb) ((ua8) this.a).G1).f(false);
    }

    @Override
    public final boolean c1(View view, float f, float f2) {
        nm6 nm6Var = (nm6) this.a;
        nm6.n(view, f, f2);
        gl.r(nm6Var.I);
        nm6.k(nm6Var);
        nm6Var.m(true, false, f);
        nm6Var.invalidate();
        nm6Var.R.a(true, true);
        return true;
    }

    @Override
    public final void c2(float f) {
        ar8 ar8Var = (ar8) this.a;
        zcb zcbVar = ar8Var.d;
        if (zcbVar == null) {
            return;
        }
        zcbVar.t0 = f;
        zcbVar.j = true;
        ar8Var.y(true);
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
        ((yq5) this.a).e(arrayList, false);
    }

    @Override
    public final void e2(int i, long j) {
        ArrayList arrayList;
        ar8 ar8Var = (ar8) this.a;
        zcb zcbVar = ar8Var.d;
        if (zcbVar != null && (arrayList = zcbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((zcb) ar8Var.d.T.get(i)).X = j;
        }
    }

    @Override
    public final void f(int i) {
        nm2 nm2Var = ((ar8) this.a).F;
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
        ar8 ar8Var = (ar8) this.a;
        zcb zcbVar = ar8Var.d;
        if (zcbVar == null) {
            return;
        }
        zcbVar.r0 = j;
        zcbVar.j = true;
        ar8Var.y(true);
    }

    @Override
    public final ByteBuffer g() {
        tr6 tr6Var = (tr6) this.a;
        tr6Var.p.c();
        return (ByteBuffer) tr6Var.p.f;
    }

    @Override
    public final float get() {
        qg8 qg8Var = (qg8) this.a;
        h11 currentBrush = qg8Var.M0.getCurrentBrush();
        int i = qg8Var.F1;
        if (currentBrush == null) {
            return gb8.e(i).i;
        }
        return gb8.e(i).f(String.valueOf(h11.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override
    public final float getBlurAngle() {
        return ((tr6) this.a).t;
    }

    @Override
    public final float getBlurExcludeBlurSize() {
        return ((tr6) this.a).s;
    }

    @Override
    public final PointF getBlurExcludePoint() {
        return ((tr6) this.a).r;
    }

    @Override
    public final float getBlurExcludeSize() {
        return ((tr6) this.a).q;
    }

    @Override
    public final int getBlurType() {
        return ((tr6) this.a).n;
    }

    @Override
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override
    public final float getContrastValue() {
        return m00.B(((tr6) this.a).d, 100.0f, 0.3f, 1.0f);
    }

    @Override
    public final float getEnhanceValue() {
        return ((tr6) this.a).a / 100.0f;
    }

    @Override
    public final float getExposureValue() {
        return ((tr6) this.a).c / 100.0f;
    }

    @Override
    public final float getFadeValue() {
        return ((tr6) this.a).g / 100.0f;
    }

    @Override
    public final float getGrainValue() {
        return (((tr6) this.a).m / 100.0f) * 0.04f;
    }

    @Override
    public final float getHighlightsValue() {
        return m00.z(((tr6) this.a).j, 0.75f, 100.0f, 100.0f);
    }

    @Override
    public final long getLongPressDuration() {
        return (ViewConfiguration.getLongPressTimeout() * 750) / 1000;
    }

    @Override
    public final float getSaturationValue() {
        float f = ((tr6) this.a).f / 100.0f;
        if (f > 0.0f) {
            f *= 1.05f;
        }
        return f + 1.0f;
    }

    @Override
    public final float getShadowsValue() {
        return m00.z(((tr6) this.a).k, 0.55f, 100.0f, 100.0f);
    }

    @Override
    public final float getSharpenValue() {
        return m00.B(((tr6) this.a).o, 100.0f, 0.6f, 0.11f);
    }

    @Override
    public final float getSoftenSkinValue() {
        return ((tr6) this.a).b / 100.0f;
    }

    @Override
    public final int getTintHighlightsColor() {
        return ((tr6) this.a).i;
    }

    @Override
    public final float getTintHighlightsIntensityValue() {
        if (((tr6) this.a).i == 0) {
            return 0.0f;
        }
        return 0.5f;
    }

    @Override
    public final int getTintShadowsColor() {
        return ((tr6) this.a).h;
    }

    @Override
    public final float getTintShadowsIntensityValue() {
        if (((tr6) this.a).h == 0) {
            return 0.0f;
        }
        return 0.5f;
    }

    @Override
    public final float getVignetteValue() {
        return ((tr6) this.a).l / 100.0f;
    }

    @Override
    public final float getWarmthValue() {
        return ((tr6) this.a).e / 100.0f;
    }

    @Override
    public final void h() {
        vfb vfbVar = (vfb) this.a;
        vfbVar.C0(null, true);
        if (vfbVar.C0) {
            rgb rgbVar = vfbVar.u2;
            rgbVar.d1.f.l();
            rgbVar.l0(-1, false, true);
            vfbVar.C0 = false;
        }
        vfbVar.N0(false);
    }

    @Override
    public final void h1(boolean z) {
        fu9 fu9Var;
        rgb rgbVar = ((ggb) ((ar8) this.a)).D0;
        vfb vfbVar = rgbVar.w1;
        if (vfbVar != null) {
            fu9 fu9Var2 = null;
            if (!z) {
                if (vfbVar.getSelectedEntity() instanceof fu9) {
                    rgbVar.w1.C0(null, true);
                }
            } else if (!(vfbVar.getSelectedEntity() instanceof fu9)) {
                d18 d18Var = rgbVar.w1.H0;
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 < d18Var.getChildCount()) {
                        View childAt = d18Var.getChildAt(i2);
                        if (childAt instanceof fu9) {
                            fu9Var = (fu9) childAt;
                            break;
                        }
                        i2++;
                    } else {
                        fu9Var = null;
                        break;
                    }
                }
                if (fu9Var != null) {
                    vfb vfbVar2 = rgbVar.w1;
                    d18 d18Var2 = vfbVar2.H0;
                    while (true) {
                        if (i >= d18Var2.getChildCount()) {
                            break;
                        }
                        View childAt2 = d18Var2.getChildAt(i);
                        if (childAt2 instanceof fu9) {
                            fu9Var2 = (fu9) childAt2;
                            break;
                        }
                        i++;
                    }
                    vfbVar2.C0(fu9Var2, true);
                }
            }
        }
    }

    @Override
    public final void i(View view, float f, float f2) {
        nm6 nm6Var = (nm6) this.a;
        nm6.n(view, f, f2);
        nm6Var.m(false, true, f);
        gl.e3(nm6Var.I, 450L);
        View view2 = nm6Var.P;
        if (view2 != null) {
            view2.performClick();
        }
        nm6Var.P = null;
        nm6Var.invalidate();
        nm6Var.R.a(false, true);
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
        is4 is4Var = (is4) this.a;
        es4 es4Var = (es4) is4Var.F.pollLast();
        if (es4Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = es4Var.a;
        int i = es4Var.b;
        fr4 n = is4Var.c.n(str);
        if (n == null) {
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
            return;
        }
        n.x(i, q9Var.a, q9Var.b);
    }

    @Override
    public final void k2(long j) {
        ar8 ar8Var = (ar8) this.a;
        zcb zcbVar = ar8Var.d;
        if (zcbVar == null) {
            return;
        }
        zcbVar.D = j;
        zcbVar.j = true;
        ar8Var.w(true);
    }

    @Override
    public final void l(kz2 kz2Var) {
        dp7 dp7Var = (dp7) this.a;
        dp7Var.t1 = true;
        String str = kz2Var.c;
        dp7Var.D1.setText(str);
        dp7Var.B0(str, kz2Var);
        dp7Var.t1 = false;
        gl.e3(new ja7(this, (byte) 9), 300L);
        dp7Var.F1.requestFocus();
        cp7 cp7Var = dp7Var.F1;
        cp7Var.setSelection(cp7Var.length());
    }

    @Override
    public final void m() {
        ((qt7) this.a).a();
    }

    @Override
    public final void n(boolean z, float f) {
        String a0;
        sb6 sb6Var = (sb6) this.a;
        ub6 ub6Var = sb6Var.E;
        int round = Math.round(f * 100.0f);
        if (round != mb6.c()) {
            mb6.g = xye.b(round, 0, 100);
            mb6.k();
            mb6.d(false);
            ub6Var.c0();
            ArrayList arrayList = ub6Var.s;
            if (arrayList.isEmpty()) {
                ub6Var.b0();
            } else if (arrayList.size() >= 2) {
                if (mb6.c() <= 0) {
                    a0 = ue6.M0(2131748617, null);
                } else if (mb6.c() >= 100) {
                    a0 = ue6.M0(2131748616, null);
                } else {
                    a0 = ue6.a0(null, null, 2131748618, String.format("%d%%", Integer.valueOf(mb6.c())));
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
        ar8 ar8Var = (ar8) this.a;
        zcb zcbVar = ar8Var.d;
        if (zcbVar == null) {
            return;
        }
        zcbVar.s0 = f;
        zcbVar.j = true;
        ar8Var.y(true);
    }

    @Override
    public final void o(z77 z77Var) {
        ((bhb) ((ua8) this.a).G1).f(true);
    }

    @Override
    public final void onFirstFrameRendered() {
        gq6 gq6Var = (gq6) this.a;
        Surface surface = gq6Var.v1;
        if (surface != null) {
            gq6Var.c1.q(surface);
            gq6Var.y1 = true;
        }
    }

    @Override
    public final void p() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ((yq5) this.a).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void q() {
        gq6 gq6Var = (gq6) this.a;
        if (gq6Var.v1 != null) {
            gq6Var.Y0(0, 1);
        }
    }

    @Override
    public final void r(View view, float f, float f2) {
        nm6 nm6Var = (nm6) this.a;
        nm6.n(view, f, f2);
        nm6Var.m(false, true, f);
        gl.e3(nm6Var.I, 450L);
        nm6Var.P = null;
        nm6Var.invalidate();
        nm6Var.R.a(false, true);
    }

    @Override
    public final void r0(boolean z) {
        pc8 pc8Var = ((qc8) this.a).a;
        if (pc8Var != null) {
            ((cf8) pc8Var).b(z);
        }
    }

    @Override
    public final void s(float f) {
        ar8 ar8Var = (ar8) this.a;
        zcb zcbVar = ar8Var.d;
        if (zcbVar == null) {
            return;
        }
        zcbVar.u0 = f;
        zcbVar.j = true;
        ar8Var.b();
    }

    @Override
    public final void s1(float f, int i) {
        ArrayList arrayList;
        ar8 ar8Var = (ar8) this.a;
        zcb zcbVar = ar8Var.d;
        if (zcbVar != null && (arrayList = zcbVar.T) != null && i >= 0 && i < arrayList.size()) {
            ((zcb) ar8Var.d.T.get(i)).V = f;
        }
    }

    @Override
    public final void t() {
        c84 c84Var = ((gq6) this.a).Y;
        if (c84Var != null) {
            c84Var.a();
        }
    }

    @Override
    public final void u(String str) {
        ((yd8) this.a).l0(str);
    }

    @Override
    public final void v(l21 l21Var, v11 v11Var, w11 w11Var, fw fwVar) {
        ((hi8) this.a).g(false, v11Var, w11Var, fwVar);
    }

    @Override
    public final void v1(float f) {
        ar8 ar8Var = (ar8) this.a;
        zcb zcbVar = ar8Var.d;
        if (zcbVar == null) {
            return;
        }
        zcbVar.F = f;
        zcbVar.j = true;
        ar8Var.w(true);
    }

    @Override
    public final void w0(boolean z) {
        ar8 ar8Var = (ar8) this.a;
        if (ar8Var.i()) {
            ar8Var.F.getClass();
        }
        ar8Var.x(-4, z);
    }

    @Override
    public final void x0() {
        pc8 pc8Var = ((qc8) this.a).a;
        if (pc8Var != null) {
            PhotoViewer photoViewer = ((cf8) pc8Var).a;
            if (photoViewer.d2 == 1) {
                photoViewer.H2 = true;
                photoViewer.B2();
            }
        }
    }

    @Override
    public final void y(float f) {
        ar8 ar8Var = (ar8) this.a;
        zcb zcbVar = ar8Var.d;
        if (zcbVar == null) {
            return;
        }
        zcbVar.G = f;
        zcbVar.j = true;
        ar8Var.b();
    }

    @Override
    public final boolean z() {
        return false;
    }

    public sq3(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this.a = new GestureDetector(context, onGestureListener, null);
    }

    public sq3() {
        this.a = new Bundle();
    }

    public sq3(Object obj) {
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
    public final void a(hlc hlcVar) {
    }

    @Override
    public final void e(zt7 zt7Var) {
    }

    @Override
    public final void I(float f, float f2) {
    }

    @Override
    public final void j(float f, float f2) {
    }

    @Override
    public final Object mo14get() {
        return new e64((k19) ((eo3) this.a).b);
    }
}
