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
public final class oz3 implements d29, oi4, aw7, lq4, r9, rn5, pja, vc8, e29, e28, e4a, sk2, fmc, h03, j09, c64, fj8, a63, je8, skc, x21 {
    public final byte a;
    public Object b;

    public oz3(byte b) {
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
            ((ur5) this.b).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final oz3 C(wn5 wn5Var) {
        n36 n36Var = (n36) this.b;
        LatLng latLng = new LatLng(wn5Var.a, wn5Var.b);
        n36Var.getClass();
        double d = n36Var.b;
        double d2 = latLng.a;
        n36Var.b = Math.min(d, d2);
        n36Var.c = Math.max(n36Var.c, d2);
        boolean isNaN = Double.isNaN(n36Var.d);
        double d3 = latLng.b;
        if (isNaN) {
            n36Var.d = d3;
            n36Var.e = d3;
            return this;
        }
        double d4 = n36Var.d;
        double d5 = n36Var.e;
        if (d4 > d5 ? !(d4 <= d3 || d3 <= d5) : !(d4 <= d3 && d3 <= d5)) {
            if (((d4 - d3) + 360.0d) % 360.0d < ((d3 - d5) + 360.0d) % 360.0d) {
                n36Var.d = d3;
                return this;
            }
            n36Var.e = d3;
        }
        return this;
    }

    @Override
    public final boolean D() {
        if (pl.E3()) {
            ((fd5) this.b).X0().k(0L, 33, null, null, null, null);
            return true;
        }
        return true;
    }

    @Override
    public final void D1(View view, float f, float f2) {
        in6 in6Var = (in6) this.b;
        in6.n(view, f, f2);
        in6Var.m(false, false, f);
        in6Var.invalidate();
    }

    public final void E(int i, long j) {
        vp6 vp6Var = (vp6) this.b;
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
                                                                        vp6Var.h(i);
                                                                        vp6Var.B.f = -1;
                                                                        return;
                                                                    }
                                                                    vp6Var.h(i);
                                                                    vp6Var.B.f = 5;
                                                                    return;
                                                                }
                                                                vp6Var.h(i);
                                                                vp6Var.B.f = 3;
                                                                return;
                                                            }
                                                            vp6Var.h(i);
                                                            vp6Var.B.f = 1;
                                                            return;
                                                        }
                                                        vp6Var.h(i);
                                                        vp6Var.B.f = 2;
                                                        return;
                                                    case 152:
                                                        rp6 k = vp6Var.k(i);
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        k.d = z;
                                                        return;
                                                    case 155:
                                                        vp6Var.X = vp6Var.p(j);
                                                        return;
                                                    case 159:
                                                        vp6Var.h(i);
                                                        vp6Var.B.Q = (int) j;
                                                        return;
                                                    case 176:
                                                        vp6Var.h(i);
                                                        vp6Var.B.o = (int) j;
                                                        return;
                                                    case 179:
                                                        if (!vp6Var.C) {
                                                            vp6Var.g(i);
                                                            vp6Var.H = vp6Var.p(j);
                                                            return;
                                                        }
                                                        return;
                                                    case 186:
                                                        vp6Var.h(i);
                                                        vp6Var.B.p = (int) j;
                                                        return;
                                                    case 215:
                                                        vp6Var.h(i);
                                                        vp6Var.B.d = (int) j;
                                                        return;
                                                    case 231:
                                                        vp6Var.T = vp6Var.p(j);
                                                        return;
                                                    case 238:
                                                        vp6Var.e0 = (int) j;
                                                        return;
                                                    case 247:
                                                        if (!vp6Var.C) {
                                                            vp6Var.g(i);
                                                            vp6Var.I = (int) j;
                                                            return;
                                                        }
                                                        return;
                                                    case 251:
                                                        vp6Var.f0 = true;
                                                        return;
                                                    case 16871:
                                                        vp6Var.h(i);
                                                        vp6Var.B.i = (int) j;
                                                        return;
                                                    case 16980:
                                                        if (j != 3) {
                                                            throw g38.a("ContentCompAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17029:
                                                        if (j < 1 || j > 2) {
                                                            throw g38.a("DocTypeReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 17143:
                                                        if (j != 1) {
                                                            throw g38.a("EBMLReadVersion " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18401:
                                                        if (j != 5) {
                                                            throw g38.a("ContentEncAlgo " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 18408:
                                                        if (j != 1) {
                                                            throw g38.a("AESSettingsCipherMode " + j + " not supported", null);
                                                        }
                                                        return;
                                                    case 21420:
                                                        vp6Var.E = j + vp6Var.u;
                                                        return;
                                                    case 21432:
                                                        int i3 = (int) j;
                                                        vp6Var.h(i);
                                                        if (i3 != 0) {
                                                            if (i3 != 1) {
                                                                if (i3 != 3) {
                                                                    if (i3 == 15) {
                                                                        vp6Var.B.z = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                vp6Var.B.z = 1;
                                                                return;
                                                            }
                                                            vp6Var.B.z = 2;
                                                            return;
                                                        }
                                                        vp6Var.B.z = 0;
                                                        return;
                                                    case 21680:
                                                        vp6Var.h(i);
                                                        vp6Var.B.r = (int) j;
                                                        return;
                                                    case 21682:
                                                        vp6Var.h(i);
                                                        vp6Var.B.t = (int) j;
                                                        return;
                                                    case 21690:
                                                        vp6Var.h(i);
                                                        vp6Var.B.s = (int) j;
                                                        return;
                                                    case 21930:
                                                        vp6Var.h(i);
                                                        up6 up6Var = vp6Var.B;
                                                        if (j == 1) {
                                                            z = true;
                                                        }
                                                        up6Var.a0 = z;
                                                        return;
                                                    case 21938:
                                                        vp6Var.h(i);
                                                        vp6Var.B.q = (int) j;
                                                        return;
                                                    case 21998:
                                                        vp6Var.h(i);
                                                        vp6Var.B.h = (int) j;
                                                        return;
                                                    case 22186:
                                                        vp6Var.h(i);
                                                        vp6Var.B.U = j;
                                                        return;
                                                    case 22203:
                                                        vp6Var.h(i);
                                                        vp6Var.B.V = j;
                                                        return;
                                                    case 25188:
                                                        vp6Var.h(i);
                                                        vp6Var.B.R = (int) j;
                                                        return;
                                                    case 30114:
                                                        vp6Var.g0 = j;
                                                        return;
                                                    case 30321:
                                                        vp6Var.h(i);
                                                        int i4 = (int) j;
                                                        if (i4 != 0) {
                                                            if (i4 != 1) {
                                                                if (i4 != 2) {
                                                                    if (i4 == 3) {
                                                                        vp6Var.B.u = 3;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                vp6Var.B.u = 2;
                                                                return;
                                                            }
                                                            vp6Var.B.u = 1;
                                                            return;
                                                        }
                                                        vp6Var.B.u = 0;
                                                        return;
                                                    case 2352003:
                                                        vp6Var.h(i);
                                                        vp6Var.B.g = (int) j;
                                                        return;
                                                    case 2807729:
                                                        vp6Var.v = j;
                                                        return;
                                                    default:
                                                        switch (i) {
                                                            case 21945:
                                                                vp6Var.h(i);
                                                                int i5 = (int) j;
                                                                if (i5 != 1) {
                                                                    if (i5 == 2) {
                                                                        vp6Var.B.C = 1;
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                vp6Var.B.C = 2;
                                                                return;
                                                            case 21946:
                                                                vp6Var.h(i);
                                                                int g = tn2.g((int) j);
                                                                if (g != -1) {
                                                                    vp6Var.B.B = g;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21947:
                                                                vp6Var.h(i);
                                                                int f = tn2.f((int) j);
                                                                if (f != -1) {
                                                                    vp6Var.B.A = f;
                                                                    return;
                                                                }
                                                                return;
                                                            case 21948:
                                                                vp6Var.h(i);
                                                                vp6Var.B.D = (int) j;
                                                                return;
                                                            case 21949:
                                                                vp6Var.h(i);
                                                                vp6Var.B.E = (int) j;
                                                                return;
                                                            default:
                                                                return;
                                                        }
                                                }
                                            }
                                            vp6Var.h(i);
                                            vp6Var.B.e = j;
                                            return;
                                        }
                                        vp6Var.k(i).a = j;
                                        return;
                                    } else if (j != 1) {
                                        throw g38.a("ContentEncodingScope " + j + " not supported", null);
                                    } else {
                                        return;
                                    }
                                } else if (j != 0) {
                                    throw g38.a("ContentEncodingOrder " + j + " not supported", null);
                                } else {
                                    return;
                                }
                            } else if (!vp6Var.C) {
                                vp6Var.g(i);
                                if (vp6Var.J == -1) {
                                    vp6Var.J = j;
                                    return;
                                }
                                return;
                            } else {
                                return;
                            }
                        } else if (!vp6Var.C) {
                            vp6Var.g(i);
                            if (vp6Var.K == -1) {
                                vp6Var.K = j;
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                    vp6Var.k(i).c = j;
                    return;
                }
                vp6Var.k(i).b = j;
                return;
            }
            vp6Var.k(i).e = j;
            return;
        }
        vp6Var.h(i);
        up6 up6Var2 = vp6Var.B;
        if (j == 1) {
            z = true;
        }
        up6Var2.b0 = z;
    }

    @Override
    public final void E0(java.lang.Object r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oz3.E0(java.lang.Object):void");
    }

    public final void F(gl6 gl6Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        sl6 sl6Var = (sl6) this.b;
        boolean z5 = true;
        sl6Var.O = true;
        tl6 tl6Var = sl6Var.h0;
        tl6Var.K = false;
        tl6Var.B1(0, false);
        if (pl.N1()) {
            if (tl6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
                z = true;
            } else {
                z = false;
            }
            if (tl6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i = Build.VERSION.SDK_INT;
            if (i >= 28 && tl6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") != 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (i >= 26 && tl6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") != 0) {
                z4 = false;
            } else {
                z4 = true;
            }
            pl6 pl6Var = sl6Var.a;
            if (pl6Var != null && "888".equals(pl6Var.getText())) {
                z = true;
                z2 = true;
                z3 = true;
                z4 = true;
            }
            if (tl6Var.w) {
                tl6Var.r.clear();
                if (!z) {
                    tl6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z2) {
                    tl6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z3) {
                    tl6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z4 && i >= 26) {
                    tl6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!tl6Var.r.isEmpty()) {
                    SharedPreferences e1 = ah7.e1();
                    if (!e1.getBoolean("firstlogin", true) && !tl6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !tl6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            tl6Var.getParentActivity().requestPermissions((String[]) tl6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            ve4.g(e, true);
                            return;
                        }
                    }
                    e1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tl6Var.getParentActivity());
                    alertDialog$Builder.j(qf6.M0(2131751728, "Continue"), null);
                    int i2 = 2131623958;
                    qd qdVar = alertDialog$Builder.a;
                    if (!z && (!z2 || !z3)) {
                        qdVar.U = qf6.M0(2131754259, "AllowReadCallAndLog");
                    } else if (z2 && z3) {
                        qdVar.U = qf6.M0(2131754260, "AllowReadCall");
                        i2 = 2131624067;
                    } else {
                        qdVar.U = qf6.M0(2131754258, "AllowReadCallLog");
                    }
                    int i3 = wtb.L5;
                    alertDialog$Builder.l(i2, 46, wtb.w0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    tl6Var.h = tl6Var.showDialog(qdVar);
                    sl6Var.O = true;
                    return;
                }
            }
            z5 = true;
        }
        rl6 rl6Var = new rl6((byte) 0, this, gl6Var);
        int i4 = gl6.G;
        gl6Var.h.f(z5, z5);
        pl.f3(rl6Var, 400L);
    }

    public final void G(String str, Bitmap bitmap) {
        ct ctVar = MediaMetadataCompat.d;
        if (ctVar.containsKey(str) && ((Integer) ctVar.get(str)).intValue() != 2) {
            pf6.i(en4.x("The ", str, " key cannot be used to put a Bitmap"));
        } else {
            ((Bundle) this.b).putParcelable(str, bitmap);
        }
    }

    public final void H(long j) {
        ct ctVar = MediaMetadataCompat.d;
        if (ctVar.containsKey("android.media.metadata.DURATION") && ((Integer) ctVar.get("android.media.metadata.DURATION")).intValue() != 0) {
            pf6.i("The android.media.metadata.DURATION key cannot be used to put a long");
        } else {
            ((Bundle) this.b).putLong("android.media.metadata.DURATION", j);
        }
    }

    @Override
    public final void J(u87 u87Var) {
        ((yhb) ((ob8) this.b).K1).f(false);
    }

    public final void K(String str, String str2) {
        ct ctVar = MediaMetadataCompat.d;
        if (ctVar.containsKey(str) && ((Integer) ctVar.get(str)).intValue() != 1) {
            pf6.i(en4.x("The ", str, " key cannot be used to put a String"));
        } else {
            ((Bundle) this.b).putCharSequence(str, str2);
        }
    }

    @Override
    public final k64 L() {
        return ((sgb) this.b).D0;
    }

    @Override
    public final void M(float f) {
        kh8 kh8Var = (kh8) this.b;
        ac8.e(kh8Var.J1).k(String.valueOf(u11.a.indexOf(kh8Var.Q0.getCurrentBrush())), f);
        emb embVar = kh8Var.E1;
        embVar.c = f;
        kh8Var.w0(embVar, null);
    }

    public final void N(long j, int i, long j2) {
        vp6 vp6Var = (vp6) this.b;
        vp6Var.q0.getClass();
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
                                                if (i == 183 && !vp6Var.C) {
                                                    vp6Var.g(i);
                                                    vp6Var.I = -1;
                                                    vp6Var.J = -1L;
                                                    vp6Var.K = -1L;
                                                    return;
                                                }
                                                return;
                                            }
                                            ?? obj = new Object();
                                            obj.b = -9223372036854775807L;
                                            obj.c = -9223372036854775807L;
                                            vp6Var.A = obj;
                                            return;
                                        } else if (vp6Var.P != -1 && !vp6Var.S) {
                                            vp6Var.Q = true;
                                            return;
                                        } else {
                                            vp6Var.m();
                                            return;
                                        }
                                    } else if (!vp6Var.C) {
                                        vp6Var.G = true;
                                        return;
                                    } else {
                                        return;
                                    }
                                }
                                long j3 = vp6Var.u;
                                if (j3 != -1 && j3 != j) {
                                    throw g38.a("Multiple Segment elements not supported", null);
                                }
                                vp6Var.u = j;
                                vp6Var.t = j2;
                                return;
                            }
                            vp6Var.h(i);
                            vp6Var.B.j = true;
                            return;
                        }
                        vp6Var.D = -1;
                        vp6Var.E = -1L;
                        return;
                    } else if (!vp6Var.C) {
                        vp6Var.g(i);
                        vp6Var.H = -9223372036854775807L;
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
                vp6Var.B = obj2;
                obj2.a = vp6Var.y;
                return;
            }
            vp6Var.f0 = false;
            vp6Var.g0 = 0L;
            return;
        }
        vp6Var.k(i).h = null;
        vp6Var.k(i).i = null;
    }

    public final void O(int i, String str) {
        vp6 vp6Var = (vp6) this.b;
        if (i != 133) {
            if (i != 134) {
                if (i != 17026) {
                    if (i != 17276) {
                        if (i != 21358) {
                            if (i != 2274716) {
                                return;
                            }
                            vp6Var.h(i);
                            vp6Var.B.c0 = str;
                            return;
                        }
                        vp6Var.h(i);
                        vp6Var.B.b = str;
                        return;
                    }
                    vp6Var.k(i).i = str;
                    return;
                } else if (!"webm".equals(str) && !"matroska".equals(str)) {
                    throw g38.a("DocType " + str + " not supported", null);
                } else {
                    vp6Var.y = str.equals("webm");
                    return;
                }
            }
            vp6Var.h(i);
            vp6Var.B.c = str;
            return;
        }
        vp6Var.k(i).h = str;
    }

    @Override
    public final void Q() {
        jd8 jd8Var = ((kd8) this.b).a;
        if (jd8Var != null) {
            ((vf8) jd8Var).a.f0.invalidate();
        }
    }

    @Override
    public final boolean V0(float f, float f2) {
        in6 in6Var = (in6) this.b;
        View view = null;
        in6Var.P = null;
        int childCount = in6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = in6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        if (view != null && !in6Var.Q.contains(view)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean W0(View view, float f, float f2) {
        in6 in6Var = (in6) this.b;
        in6.n(view, f, f2);
        pl.r(in6Var.I);
        in6.k(in6Var);
        in6Var.m(true, false, f);
        in6Var.invalidate();
        in6Var.R.a(true, true);
        return true;
    }

    @Override
    public final boolean Y1() {
        return true;
    }

    @Override
    public final void b() {
        se8 se8Var = (se8) this.b;
        se8Var.a.c0();
        se8Var.b.c0();
    }

    @Override
    public final void b0(boolean z) {
        ((kd8) this.b).c.setAspectLock(z);
    }

    @Override
    public final void c(y21 y21Var, i21 i21Var, ts0 ts0Var, k62 k62Var) {
        ((bj8) this.b).g(true, i21Var, ts0Var, k62Var);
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
        ((ur5) this.b).e(arrayList, false);
    }

    @Override
    public final boolean e0() {
        return false;
    }

    @Override
    public final void f() {
        ((ku7) this.b).a();
    }

    @Override
    public final ByteBuffer g() {
        os6 os6Var = (os6) this.b;
        os6Var.p.c();
        return (ByteBuffer) os6Var.p.f;
    }

    @Override
    public final float get() {
        kh8 kh8Var = (kh8) this.b;
        u11 currentBrush = kh8Var.Q0.getCurrentBrush();
        int i = kh8Var.J1;
        if (currentBrush == null) {
            return ac8.e(i).i;
        }
        return ac8.e(i).f(String.valueOf(u11.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override
    public final float getBlurAngle() {
        return ((os6) this.b).t;
    }

    @Override
    public final float getBlurExcludeBlurSize() {
        return ((os6) this.b).s;
    }

    @Override
    public final PointF getBlurExcludePoint() {
        return ((os6) this.b).r;
    }

    @Override
    public final float getBlurExcludeSize() {
        return ((os6) this.b).q;
    }

    @Override
    public final int getBlurType() {
        return ((os6) this.b).n;
    }

    @Override
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override
    public final float getContrastValue() {
        return a10.B(((os6) this.b).d, 100.0f, 0.3f, 1.0f);
    }

    @Override
    public final float getEnhanceValue() {
        return ((os6) this.b).a / 100.0f;
    }

    @Override
    public final float getExposureValue() {
        return ((os6) this.b).c / 100.0f;
    }

    @Override
    public final float getFadeValue() {
        return ((os6) this.b).g / 100.0f;
    }

    @Override
    public final float getGrainValue() {
        return (((os6) this.b).m / 100.0f) * 0.04f;
    }

    @Override
    public final float getHighlightsValue() {
        return a10.z(((os6) this.b).j, 0.75f, 100.0f, 100.0f);
    }

    @Override
    public final long getLongPressDuration() {
        return (ViewConfiguration.getLongPressTimeout() * 750) / 1000;
    }

    @Override
    public final float getSaturationValue() {
        float f = ((os6) this.b).f / 100.0f;
        if (f > 0.0f) {
            f *= 1.05f;
        }
        return f + 1.0f;
    }

    @Override
    public final float getShadowsValue() {
        return a10.z(((os6) this.b).k, 0.55f, 100.0f, 100.0f);
    }

    @Override
    public final float getSharpenValue() {
        return a10.B(((os6) this.b).o, 100.0f, 0.6f, 0.11f);
    }

    @Override
    public final float getSoftenSkinValue() {
        return ((os6) this.b).b / 100.0f;
    }

    @Override
    public final int getTintHighlightsColor() {
        return ((os6) this.b).i;
    }

    @Override
    public final float getTintHighlightsIntensityValue() {
        if (((os6) this.b).i == 0) {
            return 0.0f;
        }
        return 0.5f;
    }

    @Override
    public final int getTintShadowsColor() {
        return ((os6) this.b).h;
    }

    @Override
    public final float getTintShadowsIntensityValue() {
        if (((os6) this.b).h == 0) {
            return 0.0f;
        }
        return 0.5f;
    }

    @Override
    public final float getVignetteValue() {
        return ((os6) this.b).l / 100.0f;
    }

    @Override
    public final float getWarmthValue() {
        return ((os6) this.b).e / 100.0f;
    }

    @Override
    public final void h(Object obj) {
        q9 q9Var = (q9) obj;
        dt4 dt4Var = (dt4) this.b;
        zs4 zs4Var = (zs4) dt4Var.F.pollLast();
        if (zs4Var == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = zs4Var.a;
        int i = zs4Var.b;
        as4 n = dt4Var.c.n(str);
        if (n == null) {
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
            return;
        }
        n.x(i, q9Var.a, q9Var.b);
    }

    @Override
    public final void i(View view, float f, float f2) {
        in6 in6Var = (in6) this.b;
        in6.n(view, f, f2);
        in6Var.m(false, true, f);
        pl.f3(in6Var.I, 450L);
        View view2 = in6Var.P;
        if (view2 != null) {
            view2.performClick();
        }
        in6Var.P = null;
        in6Var.invalidate();
        in6Var.R.a(false, true);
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
        sgb sgbVar = (sgb) this.b;
        sgbVar.E0(null, true);
        if (sgbVar.G0) {
            ohb ohbVar = sgbVar.y2;
            ohbVar.d1.f.l();
            ohbVar.l0(-1, false, true);
            sgbVar.G0 = false;
        }
        sgbVar.P0(false);
    }

    @Override
    public final void k(e03 e03Var) {
        up7 up7Var = (up7) this.b;
        up7Var.t1 = true;
        String str = e03Var.c;
        up7Var.D1.setText(str);
        up7Var.B0(str, e03Var);
        up7Var.t1 = false;
        pl.f3(new pf7(this, (byte) 8), 300L);
        up7Var.F1.requestFocus();
        tp7 tp7Var = up7Var.F1;
        tp7Var.setSelection(tp7Var.length());
    }

    @Override
    public final boolean l() {
        return false;
    }

    @Override
    public final void n(boolean z, float f) {
        String a0;
        nc6 nc6Var = (nc6) this.b;
        pc6 pc6Var = nc6Var.E;
        int round = Math.round(f * 100.0f);
        if (round != hc6.c()) {
            hc6.g = yze.b(round, 0, 100);
            hc6.k();
            hc6.d(false);
            pc6Var.d0();
            ArrayList arrayList = pc6Var.s;
            if (arrayList.isEmpty()) {
                pc6Var.c0();
            } else if (arrayList.size() >= 2) {
                if (hc6.c() <= 0) {
                    a0 = qf6.M0(2131748614, null);
                } else if (hc6.c() >= 100) {
                    a0 = qf6.M0(2131748613, null);
                } else {
                    a0 = qf6.a0(null, null, 2131748615, String.format("%d%%", Integer.valueOf(hc6.c())));
                }
                arrayList.set(1, new jc6(2, 0, 0, 0, a0));
                pc6Var.d.g(1);
            }
            if (round <= 0 || round >= 100) {
                try {
                    nc6Var.performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override
    public final void o(u87 u87Var) {
        ((yhb) ((ob8) this.b).K1).f(true);
    }

    @Override
    public final void onFirstFrameRendered() {
        br6 br6Var = (br6) this.b;
        Surface surface = br6Var.v1;
        if (surface != null) {
            br6Var.c1.t(surface);
            br6Var.y1 = true;
        }
    }

    @Override
    public final void p() {
        br6 br6Var = (br6) this.b;
        if (br6Var.v1 != null) {
            br6Var.Y0(0, 1);
        }
    }

    @Override
    public final void q(y21 y21Var, i21 i21Var, j21 j21Var, tw twVar) {
        ((bj8) this.b).g(false, i21Var, j21Var, twVar);
    }

    @Override
    public final boolean r() {
        return !((os6) this.b).p.r();
    }

    @Override
    public final void r0(boolean z) {
        jd8 jd8Var = ((kd8) this.b).a;
        if (jd8Var != null) {
            ((vf8) jd8Var).b(z);
        }
    }

    @Override
    public final void s(View view, float f, float f2) {
        in6 in6Var = (in6) this.b;
        in6.n(view, f, f2);
        in6Var.m(false, true, f);
        pl.f3(in6Var.I, 450L);
        in6Var.P = null;
        in6Var.invalidate();
        in6Var.R.a(false, true);
    }

    @Override
    public final TextureView t() {
        return null;
    }

    @Override
    public final void v(String str) {
        ((se8) this.b).m0(str);
    }

    public final void w(int r23, int r24, defpackage.cd3 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oz3.w(int, int, cd3):void");
    }

    @Override
    public final void y() {
        y84 y84Var = ((br6) this.b).Y;
        if (y84Var != null) {
            y84Var.a();
        }
    }

    @Override
    public final void y0() {
        jd8 jd8Var = ((kd8) this.b).a;
        if (jd8Var != null) {
            PhotoViewer photoViewer = ((vf8) jd8Var).a;
            if (photoViewer.d2 == 1) {
                photoViewer.H2 = true;
                photoViewer.B2();
            }
        }
    }

    public final g45 z() {
        n36 n36Var = (n36) this.b;
        u2f.j("no included points", !Double.isNaN(n36Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(n36Var.b, n36Var.d), new LatLng(n36Var.c, n36Var.e));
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
    public final void a(imc imcVar) {
    }

    @Override
    public final void e(tu7 tu7Var) {
    }

    public oz3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public oz3(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this.a = (byte) 7;
        this.b = new GestureDetector(context, onGestureListener, null);
    }

    @Override
    public final void I(float f, float f2) {
    }

    @Override
    public final void m(float f, float f2) {
    }

    public oz3(EditText editText) {
        this.a = (byte) 0;
        this.b = new o17(editText, (byte) 24);
    }

    public oz3(Context context, Uri uri) {
        this.a = (byte) 5;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public oz3(MediaMetadataCompat mediaMetadataCompat) {
        this.a = (byte) 20;
        Bundle bundle = new Bundle(mediaMetadataCompat.a);
        this.b = bundle;
        p17.E(bundle);
    }

    @Override
    public final Object mo11get() {
        switch (this.a) {
            case 1:
                return new a74((f29) ((ku5) this.b).a);
            default:
                return this.b;
        }
    }
}
