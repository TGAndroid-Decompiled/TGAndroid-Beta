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
import android.widget.EditText;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PhotoViewer;
public final class nz3 implements c29, ni4, zv7, jq4, r9, pn5, oja, uc8, d29, d28, d4a, rk2, emc, g03, h09, b64, ej8, z53, ie8, rkc, w21 {
    public final byte a;
    public Object b;

    public nz3(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                return;
            case 20:
                this.b = new Bundle();
                return;
            default:
                this.b = new ArrayList();
                return;
        }
    }

    @Override
    public final Cursor A(Uri uri, String[] strArr, String[] strArr2) {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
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
    public final void B() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ((sr5) this.b).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public final nz3 C(un5 un5Var) {
        l36 l36Var = (l36) this.b;
        LatLng latLng = new LatLng(un5Var.a, un5Var.b);
        l36Var.getClass();
        double d = l36Var.b;
        double d2 = latLng.a;
        l36Var.b = Math.min(d, d2);
        l36Var.c = Math.max(l36Var.c, d2);
        boolean isNaN = Double.isNaN(l36Var.d);
        double d3 = latLng.b;
        if (isNaN) {
            l36Var.d = d3;
            l36Var.e = d3;
            return this;
        }
        double d4 = l36Var.d;
        double d5 = l36Var.e;
        if (d4 > d5 ? !(d4 <= d3 || d3 <= d5) : !(d4 <= d3 && d3 <= d5)) {
            if (((d4 - d3) + 360.0d) % 360.0d < ((d3 - d5) + 360.0d) % 360.0d) {
                l36Var.d = d3;
                return this;
            }
            l36Var.e = d3;
        }
        return this;
    }

    @Override
    public final boolean D() {
        if (ol.D3()) {
            ((dd5) this.b).X0().k(0L, 33, null, null, null, null);
            return true;
        }
        return true;
    }

    @Override
    public final void D1(View view, float f, float f2) {
        gn6 gn6Var = (gn6) this.b;
        gn6.n(view, f, f2);
        gn6Var.m(false, false, f);
        gn6Var.invalidate();
    }

    public final void E(int i, long j) {
        tp6 tp6Var = (tp6) this.b;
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
                                                                        tp6Var.h(i);
                                                                        tp6Var.B.f = -1;
                                                                        return;
                                                                    }
                                                                    tp6Var.h(i);
                                                                    tp6Var.B.f = 5;
                                                                    return;
                                                                }
                                                                tp6Var.h(i);
                                                                tp6Var.B.f = 3;
                                                                return;
                                                            }
                                                            tp6Var.h(i);
                                                            tp6Var.B.f = 1;
                                                            return;
                                                        }
                                                        tp6Var.h(i);
                                                        tp6Var.B.f = 2;
                                                        return;
                                                    case 152:
                                                        pp6 k = tp6Var.k(i);
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        k.d = z;
                                                        return;
                                                    case 155:
                                                        tp6Var.X = tp6Var.p(j);
                                                        return;
                                                    case 159:
                                                        tp6Var.h(i);
                                                        tp6Var.B.Q = (int) j;
                                                        return;
                                                    case 176:
                                                        tp6Var.h(i);
                                                        tp6Var.B.o = (int) j;
                                                        return;
                                                    case 179:
                                                        if (!tp6Var.C) {
                                                            tp6Var.g(i);
                                                            tp6Var.H = tp6Var.p(j);
                                                            return;
                                                        }
                                                        return;
                                                    case 186:
                                                        tp6Var.h(i);
                                                        tp6Var.B.p = (int) j;
                                                        return;
                                                    case 215:
                                                        tp6Var.h(i);
                                                        tp6Var.B.d = (int) j;
                                                        return;
                                                    case 231:
                                                        tp6Var.T = tp6Var.p(j);
                                                        return;
                                                    case 238:
                                                        tp6Var.e0 = (int) j;
                                                        return;
                                                    case 247:
                                                        if (!tp6Var.C) {
                                                            tp6Var.g(i);
                                                            tp6Var.I = (int) j;
                                                            return;
                                                        }
                                                        return;
                                                    case 251:
                                                        tp6Var.f0 = true;
                                                        return;
                                                    case 16871:
                                                        tp6Var.h(i);
                                                        tp6Var.B.i = (int) j;
                                                        return;
                                                    case 16980:
                                                        if (j != 3) {
                                                            throw f38.a("ContentCompAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17029:
                                                        if (j < 1 || j > 2) {
                                                            throw f38.a("DocTypeReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17143:
                                                        if (j != 1) {
                                                            throw f38.a("EBMLReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18401:
                                                        if (j != 5) {
                                                            throw f38.a("ContentEncAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18408:
                                                        if (j != 1) {
                                                            throw f38.a("AESSettingsCipherMode " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 21420:
                                                        tp6Var.E = j + tp6Var.u;
                                                        return;
                                                    case 21432:
                                                        int i3 = (int) j;
                                                        tp6Var.h(i);
                                                        if (i3 != 0) {
                                                            if (i3 != 1) {
                                                                if (i3 != 3) {
                                                                    if (i3 == 15) {
                                                                        tp6Var.B.z = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                tp6Var.B.z = 1;
                                                                return;
                                                            }
                                                            tp6Var.B.z = 2;
                                                            return;
                                                        }
                                                        tp6Var.B.z = 0;
                                                        return;
                                                    case 21680:
                                                        tp6Var.h(i);
                                                        tp6Var.B.r = (int) j;
                                                        return;
                                                    case 21682:
                                                        tp6Var.h(i);
                                                        tp6Var.B.t = (int) j;
                                                        return;
                                                    case 21690:
                                                        tp6Var.h(i);
                                                        tp6Var.B.s = (int) j;
                                                        return;
                                                    case 21930:
                                                        tp6Var.h(i);
                                                        sp6 sp6Var = tp6Var.B;
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        sp6Var.a0 = z;
                                                        return;
                                                    case 21938:
                                                        tp6Var.h(i);
                                                        tp6Var.B.q = (int) j;
                                                        return;
                                                    case 21998:
                                                        tp6Var.h(i);
                                                        tp6Var.B.h = (int) j;
                                                        return;
                                                    case 22186:
                                                        tp6Var.h(i);
                                                        tp6Var.B.U = j;
                                                        return;
                                                    case 22203:
                                                        tp6Var.h(i);
                                                        tp6Var.B.V = j;
                                                        return;
                                                    case 25188:
                                                        tp6Var.h(i);
                                                        tp6Var.B.R = (int) j;
                                                        return;
                                                    case 30114:
                                                        tp6Var.g0 = j;
                                                        return;
                                                    case 30321:
                                                        tp6Var.h(i);
                                                        int i4 = (int) j;
                                                        if (i4 != 0) {
                                                            if (i4 != 1) {
                                                                if (i4 != 2) {
                                                                    if (i4 == 3) {
                                                                        tp6Var.B.u = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                tp6Var.B.u = 2;
                                                                return;
                                                            }
                                                            tp6Var.B.u = 1;
                                                            return;
                                                        }
                                                        tp6Var.B.u = 0;
                                                        return;
                                                    case 2352003:
                                                        tp6Var.h(i);
                                                        tp6Var.B.g = (int) j;
                                                        return;
                                                    case 2807729:
                                                        tp6Var.v = j;
                                                        return;
                                                    default:
                                                        switch (i) {
                                                            case 21945:
                                                                tp6Var.h(i);
                                                                int i5 = (int) j;
                                                                if (i5 != 1) {
                                                                    if (i5 == 2) {
                                                                        tp6Var.B.C = 1;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                tp6Var.B.C = 2;
                                                                return;
                                                            case 21946:
                                                                tp6Var.h(i);
                                                                int g = sn2.g((int) j);
                                                                if (g != -1) {
                                                                    tp6Var.B.B = g;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21947:
                                                                tp6Var.h(i);
                                                                int f = sn2.f((int) j);
                                                                if (f != -1) {
                                                                    tp6Var.B.A = f;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21948:
                                                                tp6Var.h(i);
                                                                tp6Var.B.D = (int) j;
                                                                return;
                                                            case 21949:
                                                                tp6Var.h(i);
                                                                tp6Var.B.E = (int) j;
                                                                return;
                                                            default:
                                                                return;
                                                        }
                                                }
                                            }
                                            tp6Var.h(i);
                                            tp6Var.B.e = j;
                                            return;
                                        }
                                        tp6Var.k(i).a = j;
                                        return;
                                    } else if (j != 1) {
                                        throw f38.a("ContentEncodingScope " + j + " not supported", null);
                                    } else {
                                        return;
                                    }
                                } else if (j != 0) {
                                    throw f38.a("ContentEncodingOrder " + j + " not supported", null);
                                } else {
                                    return;
                                }
                            } else if (!tp6Var.C) {
                                tp6Var.g(i);
                                if (tp6Var.J == -1) {
                                    tp6Var.J = j;
                                    return;
                                }
                                return;
                            } else {
                                return;
                            }
                        } else if (!tp6Var.C) {
                            tp6Var.g(i);
                            if (tp6Var.K == -1) {
                                tp6Var.K = j;
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                    tp6Var.k(i).c = j;
                    return;
                }
                tp6Var.k(i).b = j;
                return;
            }
            tp6Var.k(i).e = j;
            return;
        }
        tp6Var.h(i);
        sp6 sp6Var2 = tp6Var.B;
        if (j == 1) {
            z = true;
        }
        sp6Var2.b0 = z;
    }

    @Override
    public final void E0(java.lang.Object r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nz3.E0(java.lang.Object):void");
    }

    public final void F(el6 el6Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        ql6 ql6Var = (ql6) this.b;
        boolean z5 = true;
        ql6Var.O = true;
        rl6 rl6Var = ql6Var.h0;
        rl6Var.K = false;
        rl6Var.B1(0, false);
        if (ol.M1()) {
            if (rl6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                z = true;
            } else {
                z = false;
            }
            if (rl6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 28 && rl6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") != 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (i >= 26 && rl6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") != 0) {
                z4 = false;
            } else {
                z4 = true;
            }
            nl6 nl6Var = ql6Var.a;
            if (nl6Var != null && "888".equals(nl6Var.getText())) {
                z = true;
                z2 = true;
                z3 = true;
                z4 = true;
            }
            if (rl6Var.w) {
                rl6Var.r.clear();
                if (!z) {
                    rl6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z2) {
                    rl6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z3) {
                    rl6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z4 && i >= 26) {
                    rl6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!rl6Var.r.isEmpty()) {
                    SharedPreferences e1 = yg7.e1();
                    if (!e1.getBoolean("firstlogin", true) && !rl6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !rl6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            rl6Var.getParentActivity().requestPermissions((String[]) rl6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            ue4.g(e, true);
                            return;
                        }
                    }
                    e1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rl6Var.getParentActivity());
                    alertDialog$Builder.j(of6.M0(2131751728, "Continue"), null);
                    int i2 = 2131623958;
                    pd pdVar = alertDialog$Builder.a;
                    if (!z && (!z2 || !z3)) {
                        pdVar.U = of6.M0(2131754259, "AllowReadCallAndLog");
                    } else if (z2 && z3) {
                        pdVar.U = of6.M0(2131754260, "AllowReadCall");
                        i2 = 2131624067;
                    } else {
                        pdVar.U = of6.M0(2131754258, "AllowReadCallLog");
                    }
                    int i3 = wtb.L5;
                    alertDialog$Builder.l(i2, 46, wtb.w0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    rl6Var.h = rl6Var.showDialog(pdVar);
                    ql6Var.O = true;
                    return;
                }
            }
            z5 = true;
        }
        pl6 pl6Var = new pl6((byte) 0, this, el6Var);
        int i4 = el6.G;
        el6Var.h.f(z5, z5);
        ol.e3(pl6Var, 400L);
    }

    public final void G(String str, Bitmap bitmap) {
        bt btVar = MediaMetadataCompat.d;
        if (btVar.containsKey(str) && ((Integer) btVar.get(str)).intValue() != 2) {
            nf6.i(ig4.y("The ", str, " key cannot be used to put a Bitmap"));
        } else {
            ((Bundle) this.b).putParcelable(str, bitmap);
        }
    }

    public final void H(long j) {
        bt btVar = MediaMetadataCompat.d;
        if (btVar.containsKey("android.media.metadata.DURATION") && ((Integer) btVar.get("android.media.metadata.DURATION")).intValue() != 0) {
            nf6.i("The android.media.metadata.DURATION key cannot be used to put a long");
        } else {
            ((Bundle) this.b).putLong("android.media.metadata.DURATION", j);
        }
    }

    @Override
    public final void J(s87 s87Var) {
        ((xhb) ((nb8) this.b).K1).f(false);
    }

    public final void K(String str, String str2) {
        bt btVar = MediaMetadataCompat.d;
        if (btVar.containsKey(str) && ((Integer) btVar.get(str)).intValue() != 1) {
            nf6.i(ig4.y("The ", str, " key cannot be used to put a String"));
        } else {
            ((Bundle) this.b).putCharSequence(str, str2);
        }
    }

    @Override
    public final j64 L() {
        return ((rgb) this.b).D0;
    }

    @Override
    public final void M(float f) {
        jh8 jh8Var = (jh8) this.b;
        zb8.e(jh8Var.J1).k(String.valueOf(t11.a.indexOf(jh8Var.Q0.getCurrentBrush())), f);
        dmb dmbVar = jh8Var.E1;
        dmbVar.c = f;
        jh8Var.w0(dmbVar, null);
    }

    public final void N(long j, int i, long j2) {
        tp6 tp6Var = (tp6) this.b;
        tp6Var.q0.getClass();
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
                                                if (i == 183 && !tp6Var.C) {
                                                    tp6Var.g(i);
                                                    tp6Var.I = -1;
                                                    tp6Var.J = -1L;
                                                    tp6Var.K = -1L;
                                                    return;
                                                }
                                                return;
                                            }
                                            ?? obj = new Object();
                                            obj.b = -9223372036854775807L;
                                            obj.c = -9223372036854775807L;
                                            tp6Var.A = obj;
                                            return;
                                        } else if (tp6Var.P != -1 && !tp6Var.S) {
                                            tp6Var.Q = true;
                                            return;
                                        } else {
                                            tp6Var.m();
                                            return;
                                        }
                                    } else if (!tp6Var.C) {
                                        tp6Var.G = true;
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                long j3 = tp6Var.u;
                                if (j3 != -1 && j3 != j) {
                                    throw f38.a("Multiple Segment elements not supported", null);
                                }
                                tp6Var.u = j;
                                tp6Var.t = j2;
                                return;
                            }
                            tp6Var.h(i);
                            tp6Var.B.j = true;
                            return;
                        }
                        tp6Var.D = -1;
                        tp6Var.E = -1L;
                        return;
                    } else if (!tp6Var.C) {
                        tp6Var.g(i);
                        tp6Var.H = -9223372036854775807L;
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
                tp6Var.B = obj2;
                obj2.a = tp6Var.y;
                return;
            }
            tp6Var.f0 = false;
            tp6Var.g0 = 0L;
            return;
        }
        tp6Var.k(i).h = null;
        tp6Var.k(i).i = null;
    }

    public final void O(int i, String str) {
        tp6 tp6Var = (tp6) this.b;
        if (i != 133) {
            if (i != 134) {
                if (i != 17026) {
                    if (i != 17276) {
                        if (i != 21358) {
                            if (i != 2274716) {
                                return;
                            }
                            tp6Var.h(i);
                            tp6Var.B.c0 = str;
                            return;
                        }
                        tp6Var.h(i);
                        tp6Var.B.b = str;
                        return;
                    }
                    tp6Var.k(i).i = str;
                    return;
                } else if (!"webm".equals(str) && !"matroska".equals(str)) {
                    throw f38.a("DocType " + str + " not supported", null);
                } else {
                    tp6Var.y = str.equals("webm");
                    return;
                }
            }
            tp6Var.h(i);
            tp6Var.B.c = str;
            return;
        }
        tp6Var.k(i).h = str;
    }

    @Override
    public final void Q() {
        id8 id8Var = ((jd8) this.b).a;
        if (id8Var != null) {
            ((uf8) id8Var).a.f0.invalidate();
        }
    }

    @Override
    public final boolean V0(float f, float f2) {
        gn6 gn6Var = (gn6) this.b;
        View view = null;
        gn6Var.P = null;
        int childCount = gn6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = gn6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        if (view != null && !gn6Var.Q.contains(view)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean W0(View view, float f, float f2) {
        gn6 gn6Var = (gn6) this.b;
        gn6.n(view, f, f2);
        ol.r(gn6Var.I);
        gn6.k(gn6Var);
        gn6Var.m(true, false, f);
        gn6Var.invalidate();
        gn6Var.R.a(true, true);
        return true;
    }

    @Override
    public final boolean Y1() {
        return true;
    }

    @Override
    public final void b() {
        re8 re8Var = (re8) this.b;
        re8Var.a.c0();
        re8Var.b.c0();
    }

    @Override
    public final void b0(boolean z) {
        ((jd8) this.b).c.setAspectLock(z);
    }

    @Override
    public final void c(x21 x21Var, h21 h21Var, ss0 ss0Var, j62 j62Var) {
        ((aj8) this.b).g(true, h21Var, ss0Var, j62Var);
    }

    @Override
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient != null) {
            contentProviderClient.release();
        }
    }

    @Override
    public final void d(ArrayList arrayList) {
        ((sr5) this.b).e(arrayList, false);
    }

    @Override
    public final boolean e0() {
        return false;
    }

    @Override
    public final void f() {
        ((ju7) this.b).a();
    }

    @Override
    public final ByteBuffer g() {
        ms6 ms6Var = (ms6) this.b;
        ms6Var.p.c();
        return (ByteBuffer) ms6Var.p.f;
    }

    @Override
    public final float get() {
        jh8 jh8Var = (jh8) this.b;
        t11 currentBrush = jh8Var.Q0.getCurrentBrush();
        int i = jh8Var.J1;
        if (currentBrush == null) {
            return zb8.e(i).i;
        }
        return zb8.e(i).f(String.valueOf(t11.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override
    public final float getBlurAngle() {
        return ((ms6) this.b).t;
    }

    @Override
    public final float getBlurExcludeBlurSize() {
        return ((ms6) this.b).s;
    }

    @Override
    public final PointF getBlurExcludePoint() {
        return ((ms6) this.b).r;
    }

    @Override
    public final float getBlurExcludeSize() {
        return ((ms6) this.b).q;
    }

    @Override
    public final int getBlurType() {
        return ((ms6) this.b).n;
    }

    @Override
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override
    public final float getContrastValue() {
        return z00.B(((ms6) this.b).d, 100.0f, 0.3f, 1.0f);
    }

    @Override
    public final float getEnhanceValue() {
        return ((ms6) this.b).a / 100.0f;
    }

    @Override
    public final float getExposureValue() {
        return ((ms6) this.b).c / 100.0f;
    }

    @Override
    public final float getFadeValue() {
        return ((ms6) this.b).g / 100.0f;
    }

    @Override
    public final float getGrainValue() {
        return (((ms6) this.b).m / 100.0f) * 0.04f;
    }

    @Override
    public final float getHighlightsValue() {
        return z00.z(((ms6) this.b).j, 0.75f, 100.0f, 100.0f);
    }

    @Override
    public final long getLongPressDuration() {
        return (ViewConfiguration.getLongPressTimeout() * 750) / 1000;
    }

    @Override
    public final float getSaturationValue() {
        float f = ((ms6) this.b).f / 100.0f;
        if (f > 0.0f) {
            f *= 1.05f;
        }
        return f + 1.0f;
    }

    @Override
    public final float getShadowsValue() {
        return z00.z(((ms6) this.b).k, 0.55f, 100.0f, 100.0f);
    }

    @Override
    public final float getSharpenValue() {
        return z00.B(((ms6) this.b).o, 100.0f, 0.6f, 0.11f);
    }

    @Override
    public final float getSoftenSkinValue() {
        return ((ms6) this.b).b / 100.0f;
    }

    @Override
    public final int getTintHighlightsColor() {
        return ((ms6) this.b).i;
    }

    @Override
    public final float getTintHighlightsIntensityValue() {
        if (((ms6) this.b).i == 0) {
            return 0.0f;
        }
        return 0.5f;
    }

    @Override
    public final int getTintShadowsColor() {
        return ((ms6) this.b).h;
    }

    @Override
    public final float getTintShadowsIntensityValue() {
        if (((ms6) this.b).h == 0) {
            return 0.0f;
        }
        return 0.5f;
    }

    @Override
    public final float getVignetteValue() {
        return ((ms6) this.b).l / 100.0f;
    }

    @Override
    public final float getWarmthValue() {
        return ((ms6) this.b).e / 100.0f;
    }

    @Override
    public final void h(Object obj) {
        q9 q9Var = (q9) obj;
        bt4 bt4Var = (bt4) this.b;
        xs4 xs4Var = (xs4) bt4Var.F.pollLast();
        if (xs4Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = xs4Var.a;
        int i = xs4Var.b;
        yr4 n = bt4Var.c.n(str);
        if (n == null) {
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
            return;
        }
        n.x(i, q9Var.a, q9Var.b);
    }

    @Override
    public final void i(View view, float f, float f2) {
        gn6 gn6Var = (gn6) this.b;
        gn6.n(view, f, f2);
        gn6Var.m(false, true, f);
        ol.e3(gn6Var.I, 450L);
        View view2 = gn6Var.P;
        if (view2 != null) {
            view2.performClick();
        }
        gn6Var.P = null;
        gn6Var.invalidate();
        gn6Var.R.a(false, true);
    }

    @Override
    public final int i0() {
        return 0;
    }

    @Override
    public final void invalidate() {
        ((PhotoViewer) this.b).f0.invalidate();
    }

    @Override
    public final void j() {
        rgb rgbVar = (rgb) this.b;
        rgbVar.E0(null, true);
        if (rgbVar.G0) {
            nhb nhbVar = rgbVar.y2;
            nhbVar.d1.f.l();
            nhbVar.l0(-1, false, true);
            rgbVar.G0 = false;
        }
        rgbVar.P0(false);
    }

    @Override
    public final void k(d03 d03Var) {
        tp7 tp7Var = (tp7) this.b;
        tp7Var.t1 = true;
        String str = d03Var.c;
        tp7Var.D1.setText(str);
        tp7Var.B0(str, d03Var);
        tp7Var.t1 = false;
        ol.e3(new nf7(this, (byte) 8), 300L);
        tp7Var.F1.requestFocus();
        sp7 sp7Var = tp7Var.F1;
        sp7Var.setSelection(sp7Var.length());
    }

    @Override
    public final boolean l() {
        return false;
    }

    @Override
    public final void n(boolean z, float f) {
        String a0;
        lc6 lc6Var = (lc6) this.b;
        nc6 nc6Var = lc6Var.E;
        int round = Math.round(f * 100.0f);
        if (round != fc6.c()) {
            fc6.g = yze.b(round, 0, 100);
            fc6.k();
            fc6.d(false);
            nc6Var.d0();
            ArrayList arrayList = nc6Var.s;
            if (arrayList.isEmpty()) {
                nc6Var.c0();
            } else if (arrayList.size() >= 2) {
                if (fc6.c() <= 0) {
                    a0 = of6.M0(2131748614, null);
                } else if (fc6.c() >= 100) {
                    a0 = of6.M0(2131748613, null);
                } else {
                    a0 = of6.a0(null, null, 2131748615, String.format("%d%%", Integer.valueOf(fc6.c())));
                }
                arrayList.set(1, new hc6(2, 0, 0, 0, a0));
                nc6Var.d.g(1);
            }
            if (round <= 0 || round >= 100) {
                try {
                    lc6Var.performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override
    public final void o(s87 s87Var) {
        ((xhb) ((nb8) this.b).K1).f(true);
    }

    @Override
    public final void onFirstFrameRendered() {
        zq6 zq6Var = (zq6) this.b;
        Surface surface = zq6Var.v1;
        if (surface != null) {
            zq6Var.c1.t(surface);
            zq6Var.y1 = true;
        }
    }

    @Override
    public final void p() {
        zq6 zq6Var = (zq6) this.b;
        if (zq6Var.v1 != null) {
            zq6Var.Y0(0, 1);
        }
    }

    @Override
    public final void q(x21 x21Var, h21 h21Var, i21 i21Var, sw swVar) {
        ((aj8) this.b).g(false, h21Var, i21Var, swVar);
    }

    @Override
    public final boolean r() {
        return !((ms6) this.b).p.r();
    }

    @Override
    public final void r0(boolean z) {
        id8 id8Var = ((jd8) this.b).a;
        if (id8Var != null) {
            ((uf8) id8Var).b(z);
        }
    }

    @Override
    public final void s(View view, float f, float f2) {
        gn6 gn6Var = (gn6) this.b;
        gn6.n(view, f, f2);
        gn6Var.m(false, true, f);
        ol.e3(gn6Var.I, 450L);
        gn6Var.P = null;
        gn6Var.invalidate();
        gn6Var.R.a(false, true);
    }

    @Override
    public final TextureView t() {
        return null;
    }

    @Override
    public final void v(String str) {
        ((re8) this.b).m0(str);
    }

    public final void w(int r23, int r24, defpackage.bd3 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nz3.w(int, int, bd3):void");
    }

    @Override
    public final void y() {
        x84 x84Var = ((zq6) this.b).Y;
        if (x84Var != null) {
            x84Var.a();
        }
    }

    @Override
    public final void y0() {
        id8 id8Var = ((jd8) this.b).a;
        if (id8Var != null) {
            PhotoViewer photoViewer = ((uf8) id8Var).a;
            if (photoViewer.d2 == 1) {
                photoViewer.H2 = true;
                photoViewer.B2();
            }
        }
    }

    public final e45 z() {
        l36 l36Var = (l36) this.b;
        u2f.j("no included points", !Double.isNaN(l36Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(l36Var.b, l36Var.d), new LatLng(l36Var.c, l36Var.e));
        ?? obj = new Object();
        obj.a = latLngBounds;
        return obj;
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
    public final void a(hmc hmcVar) {
    }

    @Override
    public final void e(su7 su7Var) {
    }

    public nz3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public nz3(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this.a = (byte) 7;
        this.b = new GestureDetector(context, onGestureListener, null);
    }

    @Override
    public final void I(float f, float f2) {
    }

    @Override
    public final void m(float f, float f2) {
    }

    public nz3(EditText editText) {
        this.a = (byte) 0;
        this.b = new m17(editText, (byte) 24);
    }

    public nz3(Context context, Uri uri) {
        this.a = (byte) 5;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public nz3(MediaMetadataCompat mediaMetadataCompat) {
        this.a = (byte) 20;
        Bundle bundle = new Bundle(mediaMetadataCompat.a);
        this.b = bundle;
        n17.E(bundle);
    }

    @Override
    public final Object mo11get() {
        switch (this.a) {
            case 1:
                return new z64((e29) ((iu5) this.b).a);
            default:
                return this.b;
        }
    }
}
