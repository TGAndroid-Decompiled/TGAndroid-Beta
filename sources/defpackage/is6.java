package defpackage;

import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import androidx.appcompat.widget.SearchView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.UsersSelectActivity;
public final class is6 implements TextWatcher {
    public final byte a;
    public final Object b;

    public is6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        byte b;
        w23 w23Var;
        boolean z2;
        w23 w23Var2;
        hl j;
        String str2;
        ?? r6;
        w23 w23Var3;
        w23 w23Var4;
        boolean z3;
        boolean z4;
        boolean z5;
        float f;
        String str3;
        boolean z6;
        qhe qheVar;
        ?? r3;
        hl j2;
        String obj;
        int indexOf;
        qhe qheVar2;
        int b2;
        tda tdaVar;
        float f2 = 0.0f;
        int i = 4;
        long j3 = 0;
        String str4 = "";
        ?? r13 = 0;
        hl hlVar = null;
        boolean z7 = false;
        int i2 = 1;
        switch (this.a) {
            case 0:
            case 1:
            case 2:
                return;
            case 3:
                wu6 wu6Var = (wu6) this.b;
                HashMap hashMap = wu6Var.L;
                ArrayList arrayList = wu6Var.K;
                uu6 uu6Var = wu6Var.a;
                ?? r5 = wu6Var.b;
                if (!wu6Var.O) {
                    wu6Var.O = true;
                    String i3 = wn8.i(uu6Var.getText().toString(), false);
                    uu6Var.setText(i3);
                    if (i3.length() == 0) {
                        wu6.n(wu6Var, null);
                        r5.setHintText(null);
                        wu6Var.I = (byte) 1;
                        z2 = false;
                    } else {
                        if (i3.length() > 4) {
                            while (true) {
                                if (i >= i2) {
                                    String substring = i3.substring(0, i);
                                    List list = (List) hashMap.get(substring);
                                    if (list != null) {
                                        if (list.size() > i2) {
                                            String string = kq7.g1().getString("phone_code_last_matched_".concat(substring), r13);
                                            w23Var2 = (w23) xr1.n(i2, list);
                                            if (string != null) {
                                                int size = arrayList.size();
                                                int i4 = 0;
                                                while (i4 < size) {
                                                    Object obj2 = arrayList.get(i4);
                                                    i4++;
                                                    r13 = (w23) obj2;
                                                    if (Objects.equals(r13.d, string)) {
                                                        w23Var2 = r13;
                                                    }
                                                }
                                            }
                                        } else {
                                            w23Var2 = (w23) list.get(0);
                                        }
                                    } else {
                                        w23Var2 = r13;
                                    }
                                    if (w23Var2 != null) {
                                        uu6Var.setText(substring);
                                        str = i3.substring(i) + r5.getText().toString();
                                        i3 = substring;
                                        z = true;
                                    } else {
                                        i--;
                                        r13 = 0;
                                        i2 = 1;
                                    }
                                } else {
                                    z = false;
                                    str = null;
                                }
                            }
                            if (!z) {
                                str = i3.substring(1) + r5.getText().toString();
                                i3 = i3.substring(0, 1);
                                uu6Var.setText(i3);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        int size2 = arrayList.size();
                        int i5 = 0;
                        int i6 = 0;
                        w23 w23Var5 = null;
                        while (i6 < size2) {
                            Object obj3 = arrayList.get(i6);
                            i6++;
                            w23 w23Var6 = (w23) obj3;
                            if (w23Var6.c.startsWith(i3)) {
                                int i7 = i5 + 1;
                                if (w23Var6.c.equals(i3)) {
                                    if (w23Var5 == null || !w23Var5.c.equals(w23Var6.c)) {
                                        i5 = i7;
                                    }
                                    w23Var5 = w23Var6;
                                } else {
                                    i5 = i7;
                                }
                            }
                        }
                        if (i5 == 1 && w23Var5 != null && str == null) {
                            str = i3.substring(w23Var5.c.length()) + r5.getText().toString();
                            i3 = w23Var5.c;
                            uu6Var.setText(i3);
                        }
                        List list2 = (List) hashMap.get(i3);
                        if (list2 == null) {
                            b = 0;
                            w23Var = null;
                        } else if (list2.size() > 1) {
                            String string2 = kq7.g1().getString("phone_code_last_matched_" + i3, null);
                            w23 w23Var7 = (w23) xr1.n(1, list2);
                            if (string2 != null) {
                                int size3 = arrayList.size();
                                int i8 = 0;
                                while (i8 < size3) {
                                    Object obj4 = arrayList.get(i8);
                                    i8++;
                                    w23 w23Var8 = (w23) obj4;
                                    if (Objects.equals(w23Var8.d, string2)) {
                                        w23Var = w23Var8;
                                        b = 0;
                                    }
                                }
                            }
                            w23Var = w23Var7;
                            b = 0;
                        } else {
                            b = 0;
                            w23Var = (w23) list2.get(0);
                        }
                        if (w23Var != null) {
                            wu6Var.N = true;
                            wu6Var.J = w23Var;
                            wu6Var.u(i3, w23Var);
                            wu6Var.I = b;
                        } else {
                            wu6.n(wu6Var, null);
                            r5.setHintText(null);
                            wu6Var.I = (byte) 2;
                        }
                        if (!z) {
                            uu6Var.setSelection(uu6Var.getText().length());
                        }
                        if (str != null) {
                            r5.requestFocus();
                            r5.setText(str);
                            r5.setSelection(r5.length());
                        }
                        z2 = false;
                    }
                    wu6Var.O = z2;
                    return;
                }
                return;
            case 4:
                il ilVar = il.a;
                jk7 jk7Var = (jk7) this.b;
                EditTextBoldCursor editTextBoldCursor = jk7Var.o1;
                if (editable != null && !editable.toString().isEmpty()) {
                    j = hl.i(editable.toString(), ilVar);
                } else {
                    j = hl.j(0L, ilVar);
                }
                jk7Var.C0(j, false, false, true);
                jk7Var.n1.c(editTextBoldCursor.isFocused(), !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
            case 5:
                rz7 rz7Var = (rz7) this.b;
                HashMap hashMap2 = rz7Var.u1;
                ArrayList arrayList2 = rz7Var.t1;
                if (!rz7Var.w1) {
                    rz7Var.w1 = true;
                    String i9 = wn8.i(rz7Var.G1.getText().toString(), false);
                    rz7Var.G1.setText(i9);
                    if (i9.length() == 0) {
                        rz7Var.B0(null);
                        rz7Var.I1.setHintText((String) null);
                    } else {
                        if (i9.length() > 4) {
                            while (true) {
                                if (i >= 1) {
                                    String substring2 = i9.substring(0, i);
                                    List list3 = (List) hashMap2.get(substring2);
                                    if (list3 == null) {
                                        w23Var4 = null;
                                    } else if (list3.size() > 1) {
                                        String string3 = kq7.g1().getString("phone_code_last_matched_".concat(substring2), null);
                                        w23Var4 = (w23) xr1.n(1, list3);
                                        if (string3 != null) {
                                            int size4 = arrayList2.size();
                                            int i10 = 0;
                                            while (true) {
                                                if (i10 < size4) {
                                                    Object obj5 = arrayList2.get(i10);
                                                    i10++;
                                                    w23 w23Var9 = (w23) obj5;
                                                    if (Objects.equals(w23Var9.d, string3)) {
                                                        w23Var4 = w23Var9;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        w23Var4 = (w23) list3.get(0);
                                    }
                                    if (w23Var4 != null) {
                                        rz7Var.G1.setText(substring2);
                                        str2 = i9.substring(i) + rz7Var.I1.getText().toString();
                                        i9 = substring2;
                                        r6 = true;
                                    } else {
                                        i--;
                                    }
                                } else {
                                    str2 = null;
                                    r6 = false;
                                }
                            }
                            if (r6 == false) {
                                str2 = i9.substring(1) + rz7Var.I1.getText().toString();
                                qz7 qz7Var = rz7Var.G1;
                                i9 = i9.substring(0, 1);
                                qz7Var.setText(i9);
                            }
                        } else {
                            str2 = null;
                            r6 = false;
                        }
                        int size5 = arrayList2.size();
                        w23 w23Var10 = null;
                        int i11 = 0;
                        int i12 = 0;
                        while (i12 < size5) {
                            Object obj6 = arrayList2.get(i12);
                            i12++;
                            w23 w23Var11 = (w23) obj6;
                            if (w23Var11.c.startsWith(i9)) {
                                i11++;
                                if (w23Var11.c.equals(i9)) {
                                    w23Var10 = w23Var11;
                                }
                            }
                        }
                        if (i11 == 1 && w23Var10 != null && str2 == null) {
                            str2 = i9.substring(w23Var10.c.length()) + rz7Var.I1.getText().toString();
                            qz7 qz7Var2 = rz7Var.G1;
                            String str5 = w23Var10.c;
                            qz7Var2.setText(str5);
                            i9 = str5;
                        }
                        List list4 = (List) hashMap2.get(i9);
                        if (list4 == null) {
                            w23Var3 = null;
                        } else if (list4.size() > 1) {
                            String string4 = kq7.g1().getString("phone_code_last_matched_" + i9, null);
                            w23Var3 = (w23) xr1.n(1, list4);
                            if (string4 != null) {
                                int size6 = arrayList2.size();
                                int i13 = 0;
                                while (true) {
                                    if (i13 < size6) {
                                        Object obj7 = arrayList2.get(i13);
                                        i13++;
                                        w23 w23Var12 = (w23) obj7;
                                        if (Objects.equals(w23Var12.d, string4)) {
                                            w23Var3 = w23Var12;
                                        }
                                    }
                                }
                            }
                        } else {
                            w23Var3 = (w23) list4.get(0);
                        }
                        if (w23Var3 != null) {
                            rz7Var.y1 = true;
                            rz7Var.C0(i9, w23Var3);
                        } else {
                            rz7Var.B0(null);
                            rz7Var.I1.setHintText((String) null);
                        }
                        if (r6 == false) {
                            qz7 qz7Var3 = rz7Var.G1;
                            qz7Var3.setSelection(qz7Var3.getText().length());
                        }
                        if (str2 != null && str2.length() != 0) {
                            rz7Var.I1.requestFocus();
                            rz7Var.I1.setText(str2);
                            qz7 qz7Var4 = rz7Var.I1;
                            qz7Var4.setSelection(qz7Var4.length());
                        }
                    }
                    rz7Var.w1 = false;
                    rz7Var.H0();
                    return;
                }
                return;
            case 6:
                y08 y08Var = (y08) this.b;
                if (y08Var.Q) {
                    y08Var.T1(editable.toString().trim());
                    return;
                }
                return;
            case 7:
                aa8 aa8Var = (aa8) this.b;
                if (editable != null) {
                    str4 = editable.toString();
                }
                int indexOf2 = str4.indexOf(46);
                if (!aa8Var.v1 && indexOf2 >= 0 && (str4.length() - indexOf2) - 1 > 2) {
                    editable.delete(indexOf2 + 3, str4.length());
                    return;
                }
                if (str4.isEmpty() || ".".equals(str4)) {
                    z7 = true;
                }
                if (!z7) {
                    hlVar = hl.i(str4, il.b);
                }
                if (!z7) {
                    if (hlVar == null) {
                        editable.delete(str4.length() - 1, str4.length());
                        return;
                    }
                    j3 = hlVar.b;
                }
                aa8Var.z0(j3);
                return;
            case 8:
                vf8 vf8Var = (vf8) this.b;
                if (vf8Var.r.length() == 4 && pxa.p == 0) {
                    vf8Var.n(false);
                    return;
                }
                return;
            case 9:
                zp8 zp8Var = ((bq8) this.b).w0;
                if (zp8Var != null) {
                    zp8Var.x(editable);
                    return;
                }
                return;
            case 10:
                tx8 tx8Var = (tx8) this.b;
                int length = tx8Var.a.getText().length();
                bp0 bp0Var = tx8Var.L;
                int i14 = tx8Var.y;
                if (length > (i14 * 7) / 10) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                bp0Var.a(z3, true);
                bp0 bp0Var2 = tx8Var.M;
                if (length > i14) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                bp0Var2.a(z4, true);
                tx8Var.f.l(Integer.toString(i14 - length), false);
                return;
            case 11:
                cw9 cw9Var = (cw9) this.b;
                if (cw9Var.c2 != null) {
                    cw9Var.c2 = null;
                    cw9Var.Z1.i(qo6.M0(2131754012, null), true, true);
                    wde wdeVar = cw9Var.T1;
                    if (wdeVar != null) {
                        wdeVar.O(true);
                    }
                }
                cw9Var.U0();
                return;
            case 12:
                aea aeaVar = (aea) this.b;
                ImageView imageView = aeaVar.b;
                ad adVar = aeaVar.d;
                if (adVar.length() > 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (imageView.getAlpha() != 0.0f) {
                    z7 = true;
                }
                if (z5 != z7) {
                    ViewPropertyAnimator animate = imageView.animate();
                    float f3 = 1.0f;
                    if (z5) {
                        f2 = 1.0f;
                    }
                    ViewPropertyAnimator duration = animate.alpha(f2).setDuration(150L);
                    if (z5) {
                        f = 1.0f;
                    } else {
                        f = 0.1f;
                    }
                    ViewPropertyAnimator scaleX = duration.scaleX(f);
                    if (!z5) {
                        f3 = 0.1f;
                    }
                    scaleX.scaleY(f3).start();
                }
                aeaVar.a(adVar.getText().toString());
                return;
            case 13:
                return;
            case 14:
                hia hiaVar = (hia) this.b;
                e10 e10Var = hiaVar.h;
                if (e10Var.getText() != null && an.O3(e10Var.getText(), null).length() != 0) {
                    str3 = e10Var.getText().toString();
                } else {
                    str3 = null;
                }
                hiaVar.J.u(str3, true, true);
                eja ejaVar = hiaVar.n;
                if (ejaVar != null) {
                    ejaVar.R1(null);
                    hiaVar.n.S1(TextUtils.isEmpty(str3), true);
                }
                if (e10Var != null) {
                    e10Var.clearAnimation();
                    e10Var.animate().translationX(0.0f).setInterpolator(d93.h).start();
                }
                hiaVar.b(false);
                return;
            case 15:
                ((vja) this.b).k2 = editable.toString();
                vja vjaVar = (vja) this.b;
                if (!vjaVar.T1) {
                    String str6 = vjaVar.p2;
                    String str7 = vjaVar.k2;
                    if (str7 == null) {
                        str7 = "";
                    }
                    if (!TextUtils.equals(str6, str7)) {
                        ((vja) this.b).W0();
                        vja vjaVar2 = (vja) this.b;
                        String str8 = vjaVar2.k2;
                        if (str8 != null && str8.length() > 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        vjaVar2.o2 = z6;
                    }
                    vja vjaVar3 = (vja) this.b;
                    String str9 = vjaVar3.A2;
                    String str10 = vjaVar3.k2;
                    if (str10 != null) {
                        str4 = str10;
                    }
                    if (!TextUtils.equals(str9, str4)) {
                        ((vja) this.b).V0();
                        vja vjaVar4 = (vja) this.b;
                        String str11 = vjaVar4.k2;
                        if (str11 != null && str11.length() > 3 && !TextUtils.isEmpty(kq7.w1(((vja) this.b).a).r4.X.f)) {
                            z7 = true;
                        }
                        vjaVar4.v2 = z7;
                    }
                    rja rjaVar = ((vja) this.b).r2;
                    an.r(rjaVar);
                    an.i3(rjaVar, 400L);
                    rja rjaVar2 = ((vja) this.b).C2;
                    an.r(rjaVar2);
                    an.i3(rjaVar2, 400L);
                }
                ((vja) this.b).i2.O(true);
                return;
            case 16:
                gla glaVar = (gla) this.b;
                if (!glaVar.h && (qheVar = glaVar.n) != null && editable != null) {
                    qheVar.a(editable.toString());
                    return;
                }
                return;
            case 17:
                mma mmaVar = (mma) this.b;
                EditTextBoldCursor editTextBoldCursor2 = mmaVar.l1;
                if (editable != null && !editable.toString().isEmpty() && !".".equals(editable.toString())) {
                    r3 = false;
                } else {
                    r3 = true;
                }
                if (r3 == false && (indexOf = (obj = editable.toString()).indexOf(46)) >= 0 && (obj.length() - indexOf) - 1 > 2) {
                    editable.delete(indexOf + 3, obj.length());
                }
                if (r3 == false) {
                    j2 = hl.i(editable.toString(), mmaVar.x1.a);
                } else {
                    j2 = hl.j(0L, mmaVar.x1.a);
                }
                mmaVar.A0(j2, false, false, true);
                mmaVar.k1.c(editTextBoldCursor2.isFocused(), !TextUtils.isEmpty(editTextBoldCursor2.getText()));
                return;
            case 18:
                return;
            case 19:
                mtb mtbVar = (mtb) this.b;
                if (!mtbVar.n && (qheVar2 = mtbVar.r) != null && editable != null) {
                    qheVar2.a(editable.toString());
                    return;
                }
                return;
            case 20:
                czb czbVar = (czb) this.b;
                azb azbVar = czbVar.c;
                if (azbVar != null && azbVar.getVisibility() == 0) {
                    czbVar.e();
                    return;
                }
                return;
            case 21:
                gnd gndVar = (gnd) this.b;
                if (!gndVar.x) {
                    String trim = editable.toString().trim();
                    int length2 = trim.length();
                    ip ipVar = gndVar.h;
                    if (length2 > 16) {
                        ipVar.setText("-" + (trim.length() - 16));
                        trim = trim.substring(0, 16);
                    } else {
                        ipVar.setText("");
                    }
                    qhe qheVar3 = gndVar.w;
                    if (qheVar3 != null) {
                        qheVar3.a(trim);
                    }
                    vh7 vh7Var = gndVar.n;
                    if (vh7Var != null) {
                        vh7Var.M1 = true;
                        gndVar.c.M3(vh7Var, null, false, false, false);
                        return;
                    }
                    return;
                }
                return;
            case 22:
                tud tudVar = (tud) this.b;
                if (!tudVar.L) {
                    if (tudVar.a.length() > 0) {
                        String str12 = "https://" + tudVar.getMessagesController().S2 + "/addtheme/" + ((Object) tudVar.a.getText());
                        String a0 = qo6.a0("ThemeHelpLink", null, 2131743630, str12);
                        int indexOf3 = a0.indexOf(str12);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                        if (indexOf3 >= 0) {
                            spannableStringBuilder.setSpan(new q1((byte) 8, str12, tudVar), indexOf3, str12.length() + indexOf3, 33);
                        }
                        tudVar.d.setText(TextUtils.concat(tudVar.K, "\n\n", spannableStringBuilder));
                        return;
                    }
                    tudVar.d.setText(tudVar.K);
                    return;
                }
                return;
            case 23:
                String trim2 = editable.toString().trim();
                a2e a2eVar = (a2e) this.b;
                String str13 = a2eVar.n;
                if (trim2.length() > 0) {
                    str4 = trim2.substring(0, 1).toUpperCase();
                    a2eVar.n = str4;
                } else {
                    a2eVar.n = "";
                }
                if (!str13.equals(str4)) {
                    pf6 pf6Var = new pf6(1, null);
                    pf6Var.a(a2eVar.n);
                    js9 js9Var = a2eVar.w;
                    if (js9Var != null) {
                        js9Var.b(pf6Var, true);
                        return;
                    }
                    return;
                }
                return;
            case 24:
                n4e n4eVar = (n4e) this.b;
                String lowerCase = editable.toString().trim().toLowerCase();
                n4eVar.P = lowerCase;
                if (lowerCase.startsWith("@")) {
                    n4eVar.P = n4eVar.P.substring(1);
                }
                n4eVar.l(true);
                n4eVar.n();
                return;
            case 25:
                q4b q4bVar = ((TwoStepVerificationActivity) this.b).c;
                if (editable.length() > 0) {
                    z7 = true;
                }
                q4bVar.a(z7, true);
                return;
            case 26:
                wge wgeVar = (wge) this.b;
                String obj8 = wgeVar.O.getText().toString();
                xge xgeVar = wgeVar.P;
                if (xgeVar.m1.getAdapter() == null) {
                    b2 = 0;
                } else {
                    b2 = xgeVar.m1.getAdapter().b();
                }
                xgeVar.C0(obj8);
                if (TextUtils.isEmpty(obj8) && (tdaVar = xgeVar.m1) != null) {
                    to9 adapter = tdaVar.getAdapter();
                    no9 no9Var = xgeVar.o1;
                    if (adapter != no9Var) {
                        tda tdaVar2 = xgeVar.m1;
                        tdaVar2.a2 = false;
                        tdaVar2.b2 = false;
                        tdaVar2.setAdapter(no9Var);
                        tda tdaVar3 = xgeVar.m1;
                        tdaVar3.a2 = true;
                        tdaVar3.b2 = false;
                        if (b2 == 0) {
                            xgeVar.F0(0);
                        }
                    }
                }
                xgeVar.t1.setVisibility(0);
                return;
            case 27:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) this.b;
                if (usersSelectActivity.c.length() != 0) {
                    bhe bheVar = usersSelectActivity.h;
                    boolean z8 = bheVar.n;
                    if (!z8) {
                        usersSelectActivity.R = true;
                        usersSelectActivity.Q = true;
                        if (!z8) {
                            bheVar.n = true;
                            bheVar.f();
                        }
                        usersSelectActivity.d.setFastScrollVisible(false);
                        usersSelectActivity.d.setVerticalScrollBarEnabled(true);
                        usersSelectActivity.f.d.setText(qo6.M0(2131747736, null));
                    }
                    usersSelectActivity.f.e(true, true);
                    usersSelectActivity.h.L(usersSelectActivity.c.getText().toString());
                    return;
                }
                usersSelectActivity.R = false;
                usersSelectActivity.Q = false;
                bhe bheVar2 = usersSelectActivity.h;
                if (bheVar2.n) {
                    bheVar2.n = false;
                    bheVar2.f();
                }
                usersSelectActivity.h.L(null);
                usersSelectActivity.d.setFastScrollVisible(true);
                usersSelectActivity.d.setVerticalScrollBarEnabled(false);
                usersSelectActivity.f.d.setText(qo6.M0(2131747792, null));
                return;
            case 28:
                lue lueVar = (lue) this.b;
                lueVar.n = editable.toString();
                bue bueVar = lueVar.R;
                if (bueVar != null) {
                    bueVar.invalidate();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                js6 js6Var = (js6) obj;
                bs6 bs6Var = js6Var.W;
                if (js6Var.V) {
                    js6Var.removeCallbacks(bs6Var);
                    bs6Var.run();
                    return;
                }
                return;
            case 1:
                bt6 bt6Var = (bt6) obj;
                zs6 zs6Var = bt6Var.y;
                if (bt6Var.x) {
                    bt6Var.removeCallbacks(zs6Var);
                    zs6Var.run();
                    return;
                }
                return;
            case 2:
                cu6 cu6Var = (cu6) obj;
                nt6 nt6Var = cu6Var.x0;
                if (cu6Var.w0) {
                    cu6Var.removeCallbacks(nt6Var);
                    nt6Var.run();
                    return;
                }
                return;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                return;
            case 8:
                vf8 vf8Var = (vf8) obj;
                LinkedList linkedList = vf8Var.c0;
                LinkedList linkedList2 = vf8Var.b0;
                Drawable drawable = vf8Var.a;
                if (drawable instanceof zu7) {
                    zu7 zu7Var = (zu7) drawable;
                    zu7Var.A = null;
                    zu7Var.A();
                    float f = zu7Var.f;
                    int i4 = 0;
                    boolean z2 = true;
                    if (i2 == 0 && i3 == 1) {
                        zu7Var.y(true);
                        z = true;
                    } else if (i2 == 1 && i3 == 0) {
                        zu7Var.z();
                        z = false;
                    } else {
                        z = false;
                        z2 = false;
                    }
                    if (z2) {
                        if (f >= 1.0f) {
                            vf8Var.a(zu7Var);
                            return;
                        }
                        linkedList2.offer(new y47(this, z, zu7Var, (byte) 8));
                        linkedList.offer(Boolean.valueOf(z));
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        for (int i5 = 0; i5 < linkedList2.size(); i5++) {
                            Runnable runnable = (Runnable) linkedList2.get(i5);
                            if (((Boolean) linkedList.get(i5)).booleanValue() != z) {
                                arrayList.add(runnable);
                                arrayList2.add(Integer.valueOf(i5));
                            }
                        }
                        int size = arrayList.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj2 = arrayList.get(i6);
                            i6++;
                            linkedList2.remove((Runnable) obj2);
                        }
                        int size2 = arrayList2.size();
                        while (i4 < size2) {
                            Object obj3 = arrayList2.get(i4);
                            i4++;
                            int intValue = ((Integer) obj3).intValue();
                            if (intValue < linkedList.size()) {
                                linkedList.remove(intValue);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            default:
                return;
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        p7 searchListener;
        byte b = this.a;
        int i4 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                return;
            case 13:
                SearchView searchView = (SearchView) obj;
                Editable text = searchView.J.getText();
                searchView.s0 = text;
                boolean isEmpty = TextUtils.isEmpty(text);
                searchView.u(!isEmpty);
                if (searchView.r0 && !searchView.k0 && isEmpty) {
                    searchView.O.setVisibility(8);
                } else {
                    i4 = 8;
                }
                searchView.Q.setVisibility(i4);
                searchView.q();
                searchView.t();
                charSequence.toString();
                return;
            case 14:
            case 15:
            case 16:
            case 17:
                return;
            case 18:
                n4b n4bVar = (n4b) obj;
                n4bVar.u();
                searchListener = n4bVar.getSearchListener();
                if (searchListener != null) {
                    searchListener.l(n4bVar.s);
                    return;
                }
                return;
            case 19:
            case 20:
            case 21:
                return;
            case 22:
                tud tudVar = (tud) obj;
                if (!tudVar.J) {
                    tudVar.h0(tudVar.a.getText().toString(), false);
                    return;
                }
                return;
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
                return;
            default:
                ((bwe) obj).a(charSequence.toString());
                return;
        }
    }

    private final void a(Editable editable) {
    }

    private final void b(Editable editable) {
    }

    private final void c(Editable editable) {
    }

    private final void d(Editable editable) {
    }

    private final void e(Editable editable) {
    }

    private final void f(Editable editable) {
    }

    private final void A(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void B(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void C(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void D(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void E(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void F(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void G(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void H(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void I(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void J(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void K(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void L(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void M(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void N(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void O(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void P(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void Q(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void R(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void S(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void T(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void U(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void V(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void W(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void X(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void Y(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void Z(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void a0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void e0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void f0(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void g(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void h(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void i(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void j(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void k(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void l(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void m(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void n(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void o(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void p(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void q(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void r(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void s(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void t(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void u(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void v(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void w(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void x(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void y(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void z(int i, int i2, int i3, CharSequence charSequence) {
    }
}
