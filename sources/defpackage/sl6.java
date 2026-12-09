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
import java.util.Locale;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.Wallet.WalletEngine2;
public final class sl6 implements TextWatcher {
    public final byte a;
    public final Object b;

    public sl6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        byte b;
        n03 n03Var;
        boolean z2;
        n03 n03Var2;
        ik j;
        String str2;
        ?? r6;
        n03 n03Var3;
        n03 n03Var4;
        boolean z3;
        boolean z4;
        int i;
        float f;
        String str3;
        boolean z5;
        glc glcVar;
        ?? r3;
        ik j2;
        String obj;
        int indexOf;
        glc glcVar2;
        int b2;
        t3a t3aVar;
        String str4;
        boolean z6;
        boolean z7;
        float f2 = 0.0f;
        int i2 = 4;
        long j3 = 0;
        String str5 = "";
        ?? r13 = 0;
        r13 = null;
        r13 = null;
        r13 = null;
        String str6 = null;
        ik ikVar = null;
        int i3 = 1;
        boolean z8 = false;
        switch (this.a) {
            case 0:
            case 1:
                return;
            case 2:
                mn6 mn6Var = (mn6) this.b;
                HashMap hashMap = mn6Var.I;
                ArrayList arrayList = mn6Var.H;
                kn6 kn6Var = mn6Var.a;
                ?? r5 = mn6Var.b;
                if (!mn6Var.L) {
                    mn6Var.L = true;
                    String i4 = ze8.i(kn6Var.getText().toString(), false);
                    kn6Var.setText(i4);
                    if (i4.length() == 0) {
                        mn6.n(mn6Var, null);
                        r5.setHintText(null);
                        mn6Var.F = (byte) 1;
                        z2 = false;
                    } else {
                        if (i4.length() > 4) {
                            while (true) {
                                if (i2 >= i3) {
                                    String substring = i4.substring(0, i2);
                                    List list = (List) hashMap.get(substring);
                                    if (list != null) {
                                        if (list.size() > i3) {
                                            String string = xi7.e1().getString("phone_code_last_matched_".concat(substring), r13);
                                            n03Var2 = (n03) nq1.o(i3, list);
                                            if (string != null) {
                                                int size = arrayList.size();
                                                int i5 = 0;
                                                while (i5 < size) {
                                                    Object obj2 = arrayList.get(i5);
                                                    i5++;
                                                    r13 = (n03) obj2;
                                                    if (Objects.equals(r13.d, string)) {
                                                        n03Var2 = r13;
                                                    }
                                                }
                                            }
                                        } else {
                                            n03Var2 = (n03) list.get(0);
                                        }
                                    } else {
                                        n03Var2 = r13;
                                    }
                                    if (n03Var2 != null) {
                                        kn6Var.setText(substring);
                                        str = i4.substring(i2) + r5.getText().toString();
                                        i4 = substring;
                                        z = true;
                                    } else {
                                        i2--;
                                        r13 = 0;
                                        i3 = 1;
                                    }
                                } else {
                                    z = false;
                                    str = null;
                                }
                            }
                            if (!z) {
                                str = i4.substring(1) + r5.getText().toString();
                                i4 = i4.substring(0, 1);
                                kn6Var.setText(i4);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        int size2 = arrayList.size();
                        int i6 = 0;
                        int i7 = 0;
                        n03 n03Var5 = null;
                        while (i7 < size2) {
                            Object obj3 = arrayList.get(i7);
                            i7++;
                            n03 n03Var6 = (n03) obj3;
                            if (n03Var6.c.startsWith(i4)) {
                                int i8 = i6 + 1;
                                if (n03Var6.c.equals(i4)) {
                                    if (n03Var5 == null || !n03Var5.c.equals(n03Var6.c)) {
                                        i6 = i8;
                                    }
                                    n03Var5 = n03Var6;
                                } else {
                                    i6 = i8;
                                }
                            }
                        }
                        if (i6 == 1 && n03Var5 != null && str == null) {
                            str = i4.substring(n03Var5.c.length()) + r5.getText().toString();
                            i4 = n03Var5.c;
                            kn6Var.setText(i4);
                        }
                        List list2 = (List) hashMap.get(i4);
                        if (list2 == null) {
                            b = 0;
                            n03Var = null;
                        } else if (list2.size() > 1) {
                            String string2 = xi7.e1().getString("phone_code_last_matched_" + i4, null);
                            n03 n03Var7 = (n03) nq1.o(1, list2);
                            if (string2 != null) {
                                int size3 = arrayList.size();
                                int i9 = 0;
                                while (i9 < size3) {
                                    Object obj4 = arrayList.get(i9);
                                    i9++;
                                    n03 n03Var8 = (n03) obj4;
                                    if (Objects.equals(n03Var8.d, string2)) {
                                        n03Var = n03Var8;
                                        b = 0;
                                    }
                                }
                            }
                            n03Var = n03Var7;
                            b = 0;
                        } else {
                            b = 0;
                            n03Var = (n03) list2.get(0);
                        }
                        if (n03Var != null) {
                            mn6Var.K = true;
                            mn6Var.G = n03Var;
                            mn6Var.u(i4, n03Var);
                            mn6Var.F = b;
                        } else {
                            mn6.n(mn6Var, null);
                            r5.setHintText(null);
                            mn6Var.F = (byte) 2;
                        }
                        if (!z) {
                            kn6Var.setSelection(kn6Var.getText().length());
                        }
                        if (str != null) {
                            r5.requestFocus();
                            r5.setText(str);
                            r5.setSelection(r5.length());
                        }
                        z2 = false;
                    }
                    mn6Var.L = z2;
                    return;
                }
                return;
            case 3:
                jk jkVar = jk.a;
                ad7 ad7Var = (ad7) this.b;
                EditTextBoldCursor editTextBoldCursor = ad7Var.l1;
                if (editable != null && !editable.toString().isEmpty()) {
                    j = ik.i(editable.toString(), jkVar);
                } else {
                    j = ik.j(0L, jkVar);
                }
                ad7Var.B0(j, false, false, true);
                ad7Var.k1.c(editTextBoldCursor.isFocused(), !TextUtils.isEmpty(editTextBoldCursor.getText()));
                return;
            case 4:
                sr7 sr7Var = (sr7) this.b;
                HashMap hashMap2 = sr7Var.r1;
                ArrayList arrayList2 = sr7Var.q1;
                if (!sr7Var.t1) {
                    sr7Var.t1 = true;
                    String i10 = ze8.i(sr7Var.D1.getText().toString(), false);
                    sr7Var.D1.setText(i10);
                    if (i10.length() == 0) {
                        sr7Var.A0(null);
                        sr7Var.F1.setHintText((String) null);
                    } else {
                        if (i10.length() > 4) {
                            while (true) {
                                if (i2 >= 1) {
                                    String substring2 = i10.substring(0, i2);
                                    List list3 = (List) hashMap2.get(substring2);
                                    if (list3 == null) {
                                        n03Var4 = null;
                                    } else if (list3.size() > 1) {
                                        String string3 = xi7.e1().getString("phone_code_last_matched_".concat(substring2), null);
                                        n03Var4 = (n03) nq1.o(1, list3);
                                        if (string3 != null) {
                                            int size4 = arrayList2.size();
                                            int i11 = 0;
                                            while (true) {
                                                if (i11 < size4) {
                                                    Object obj5 = arrayList2.get(i11);
                                                    i11++;
                                                    n03 n03Var9 = (n03) obj5;
                                                    if (Objects.equals(n03Var9.d, string3)) {
                                                        n03Var4 = n03Var9;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        n03Var4 = (n03) list3.get(0);
                                    }
                                    if (n03Var4 != null) {
                                        sr7Var.D1.setText(substring2);
                                        str2 = i10.substring(i2) + sr7Var.F1.getText().toString();
                                        i10 = substring2;
                                        r6 = true;
                                    } else {
                                        i2--;
                                    }
                                } else {
                                    str2 = null;
                                    r6 = false;
                                }
                            }
                            if (r6 == false) {
                                str2 = i10.substring(1) + sr7Var.F1.getText().toString();
                                rr7 rr7Var = sr7Var.D1;
                                i10 = i10.substring(0, 1);
                                rr7Var.setText(i10);
                            }
                        } else {
                            str2 = null;
                            r6 = false;
                        }
                        int size5 = arrayList2.size();
                        n03 n03Var10 = null;
                        int i12 = 0;
                        int i13 = 0;
                        while (i13 < size5) {
                            Object obj6 = arrayList2.get(i13);
                            i13++;
                            n03 n03Var11 = (n03) obj6;
                            if (n03Var11.c.startsWith(i10)) {
                                i12++;
                                if (n03Var11.c.equals(i10)) {
                                    n03Var10 = n03Var11;
                                }
                            }
                        }
                        if (i12 == 1 && n03Var10 != null && str2 == null) {
                            str2 = i10.substring(n03Var10.c.length()) + sr7Var.F1.getText().toString();
                            rr7 rr7Var2 = sr7Var.D1;
                            String str7 = n03Var10.c;
                            rr7Var2.setText(str7);
                            i10 = str7;
                        }
                        List list4 = (List) hashMap2.get(i10);
                        if (list4 == null) {
                            n03Var3 = null;
                        } else if (list4.size() > 1) {
                            String string4 = xi7.e1().getString("phone_code_last_matched_" + i10, null);
                            n03Var3 = (n03) nq1.o(1, list4);
                            if (string4 != null) {
                                int size6 = arrayList2.size();
                                int i14 = 0;
                                while (true) {
                                    if (i14 < size6) {
                                        Object obj7 = arrayList2.get(i14);
                                        i14++;
                                        n03 n03Var12 = (n03) obj7;
                                        if (Objects.equals(n03Var12.d, string4)) {
                                            n03Var3 = n03Var12;
                                        }
                                    }
                                }
                            }
                        } else {
                            n03Var3 = (n03) list4.get(0);
                        }
                        if (n03Var3 != null) {
                            sr7Var.v1 = true;
                            sr7Var.B0(i10, n03Var3);
                        } else {
                            sr7Var.A0(null);
                            sr7Var.F1.setHintText((String) null);
                        }
                        if (r6 == false) {
                            rr7 rr7Var3 = sr7Var.D1;
                            rr7Var3.setSelection(rr7Var3.getText().length());
                        }
                        if (str2 != null && str2.length() != 0) {
                            sr7Var.F1.requestFocus();
                            sr7Var.F1.setText(str2);
                            rr7 rr7Var4 = sr7Var.F1;
                            rr7Var4.setSelection(rr7Var4.length());
                        }
                    }
                    sr7Var.t1 = false;
                    sr7Var.G0();
                    return;
                }
                return;
            case 5:
                zs7 zs7Var = (zs7) this.b;
                if (zs7Var.N) {
                    zs7Var.L1(editable.toString().trim());
                    return;
                }
                return;
            case 6:
                h18 h18Var = (h18) this.b;
                if (editable != null) {
                    str5 = editable.toString();
                }
                int indexOf2 = str5.indexOf(46);
                if (!h18Var.s1 && indexOf2 >= 0 && (str5.length() - indexOf2) - 1 > 2) {
                    editable.delete(indexOf2 + 3, str5.length());
                    return;
                }
                if (str5.isEmpty() || ".".equals(str5)) {
                    z8 = true;
                }
                if (!z8) {
                    ikVar = ik.i(str5, jk.b);
                }
                if (!z8) {
                    if (ikVar == null) {
                        editable.delete(str5.length() - 1, str5.length());
                        return;
                    }
                    j3 = ikVar.b;
                }
                h18Var.y0(j3);
                return;
            case 7:
                b78 b78Var = (b78) this.b;
                if (b78Var.r.length() == 4 && bna.q == 0) {
                    b78Var.n(false);
                    return;
                }
                return;
            case 8:
                ch8 ch8Var = ((eh8) this.b).t0;
                if (ch8Var != null) {
                    ch8Var.k(editable);
                    return;
                }
                return;
            case 9:
                yo8 yo8Var = (yo8) this.b;
                int length = yo8Var.a.getText().length();
                nn0 nn0Var = yo8Var.I;
                int i15 = yo8Var.y;
                if (length > (i15 * 7) / 10) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                nn0Var.a(z3, true);
                nn0 nn0Var2 = yo8Var.J;
                if (length > i15) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                nn0Var2.a(z4, true);
                yo8Var.f.l(Integer.toString(i15 - length), false);
                return;
            case 10:
                a4a a4aVar = (a4a) this.b;
                ImageView imageView = a4aVar.b;
                gu0 gu0Var = a4aVar.d;
                if (gu0Var.length() > 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                if (imageView.getAlpha() == 0.0f) {
                    i3 = 0;
                }
                if (i != i3) {
                    ViewPropertyAnimator animate = imageView.animate();
                    float f3 = 1.0f;
                    if (i != 0) {
                        f2 = 1.0f;
                    }
                    ViewPropertyAnimator duration = animate.alpha(f2).setDuration(150L);
                    if (i != 0) {
                        f = 1.0f;
                    } else {
                        f = 0.1f;
                    }
                    ViewPropertyAnimator scaleX = duration.scaleX(f);
                    if (i == 0) {
                        f3 = 0.1f;
                    }
                    scaleX.scaleY(f3).start();
                }
                a4aVar.a(gu0Var.getText().toString());
                return;
            case 11:
                return;
            case 12:
                c8a c8aVar = (c8a) this.b;
                a00 a00Var = c8aVar.h;
                if (a00Var.getText() != null && bm.M3(a00Var.getText(), null).length() != 0) {
                    str3 = a00Var.getText().toString();
                } else {
                    str3 = null;
                }
                c8aVar.G.v(str3, true, true);
                a9a a9aVar = c8aVar.n;
                if (a9aVar != null) {
                    a9aVar.P1(null);
                    c8aVar.n.Q1(TextUtils.isEmpty(str3), true);
                }
                if (a00Var != null) {
                    a00Var.clearAnimation();
                    a00Var.animate().translationX(0.0f).setInterpolator(t63.h).start();
                }
                c8aVar.b(false);
                return;
            case 13:
                ((q9a) this.b).h2 = editable.toString();
                q9a q9aVar = (q9a) this.b;
                if (!q9aVar.Q1) {
                    String str8 = q9aVar.m2;
                    String str9 = q9aVar.h2;
                    if (str9 == null) {
                        str9 = "";
                    }
                    if (!TextUtils.equals(str8, str9)) {
                        ((q9a) this.b).V0();
                        q9a q9aVar2 = (q9a) this.b;
                        String str10 = q9aVar2.h2;
                        if (str10 != null && str10.length() > 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        q9aVar2.l2 = z5;
                    }
                    q9a q9aVar3 = (q9a) this.b;
                    String str11 = q9aVar3.x2;
                    String str12 = q9aVar3.h2;
                    if (str12 != null) {
                        str5 = str12;
                    }
                    if (!TextUtils.equals(str11, str5)) {
                        ((q9a) this.b).U0();
                        q9a q9aVar4 = (q9a) this.b;
                        String str13 = q9aVar4.h2;
                        if (str13 != null && str13.length() > 3 && !TextUtils.isEmpty(xi7.s1(((q9a) this.b).a).n4.S.f)) {
                            z8 = true;
                        }
                        q9aVar4.s2 = z8;
                    }
                    o9a o9aVar = ((q9a) this.b).o2;
                    bm.r(o9aVar);
                    bm.g3(o9aVar, 400L);
                    o9a o9aVar2 = ((q9a) this.b).z2;
                    bm.r(o9aVar2);
                    bm.g3(o9aVar2, 400L);
                }
                ((q9a) this.b).f2.O(true);
                return;
            case 14:
                zaa zaaVar = (zaa) this.b;
                if (!zaaVar.h && (glcVar = zaaVar.n) != null && editable != null) {
                    glcVar.a(editable.toString());
                    return;
                }
                return;
            case 15:
                fca fcaVar = (fca) this.b;
                EditTextBoldCursor editTextBoldCursor2 = fcaVar.i1;
                if (editable != null && !editable.toString().isEmpty() && !".".equals(editable.toString())) {
                    r3 = false;
                } else {
                    r3 = true;
                }
                if (r3 == false && (indexOf = (obj = editable.toString()).indexOf(46)) >= 0 && (obj.length() - indexOf) - 1 > 2) {
                    editable.delete(indexOf + 3, obj.length());
                }
                if (r3 == false) {
                    j2 = ik.i(editable.toString(), fcaVar.u1.a);
                } else {
                    j2 = ik.j(0L, fcaVar.u1.a);
                }
                fcaVar.z0(j2, false, false, true);
                fcaVar.h1.c(editTextBoldCursor2.isFocused(), !TextUtils.isEmpty(editTextBoldCursor2.getText()));
                return;
            case 16:
                return;
            case 17:
                hib hibVar = (hib) this.b;
                if (!hibVar.n && (glcVar2 = hibVar.r) != null && editable != null) {
                    glcVar2.a(editable.toString());
                    return;
                }
                return;
            case 18:
                nnb nnbVar = (nnb) this.b;
                lnb lnbVar = nnbVar.c;
                if (lnbVar != null && lnbVar.getVisibility() == 0) {
                    nnbVar.e();
                    return;
                }
                return;
            case 19:
                esb esbVar = (esb) this.b;
                if (!esbVar.x) {
                    String trim = editable.toString().trim();
                    int length2 = trim.length();
                    io ioVar = esbVar.h;
                    if (length2 > 16) {
                        ioVar.setText("-" + (trim.length() - 16));
                        trim = trim.substring(0, 16);
                    } else {
                        ioVar.setText("");
                    }
                    glc glcVar3 = esbVar.w;
                    if (glcVar3 != null) {
                        glcVar3.a(trim);
                    }
                    pa7 pa7Var = esbVar.n;
                    if (pa7Var != null) {
                        pa7Var.M1 = true;
                        esbVar.c.w3(pa7Var, null, false, false, false, false);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                mzb mzbVar = (mzb) this.b;
                if (!mzbVar.I) {
                    if (mzbVar.a.length() > 0) {
                        String str14 = "https://" + mzbVar.getMessagesController().P2 + "/addtheme/" + ((Object) mzbVar.a.getText());
                        String a0 = kh6.a0("ThemeHelpLink", null, 2131743767, str14);
                        int indexOf3 = a0.indexOf(str14);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                        if (indexOf3 >= 0) {
                            spannableStringBuilder.setSpan(new r1((byte) 8, str14, mzbVar), indexOf3, str14.length() + indexOf3, 33);
                        }
                        mzbVar.d.setText(TextUtils.concat(mzbVar.H, "\n\n", spannableStringBuilder));
                        return;
                    }
                    mzbVar.d.setText(mzbVar.H);
                    return;
                }
                return;
            case 21:
                String trim2 = editable.toString().trim();
                l6c l6cVar = (l6c) this.b;
                String str15 = l6cVar.n;
                if (trim2.length() > 0) {
                    str5 = trim2.substring(0, 1).toUpperCase();
                    l6cVar.n = str5;
                } else {
                    l6cVar.n = "";
                }
                if (!str15.equals(str5)) {
                    l86 l86Var = new l86(1, null);
                    l86Var.a(l6cVar.n);
                    bj9 bj9Var = l6cVar.w;
                    if (bj9Var != null) {
                        bj9Var.b(l86Var, true);
                        return;
                    }
                    return;
                }
                return;
            case 22:
                z8c z8cVar = (z8c) this.b;
                String lowerCase = editable.toString().trim().toLowerCase();
                z8cVar.M = lowerCase;
                if (lowerCase.startsWith("@")) {
                    z8cVar.M = z8cVar.M.substring(1);
                }
                z8cVar.l(true);
                z8cVar.n();
                return;
            case 23:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                kfc kfcVar = twoStepVerificationActivity.W;
                if (twoStepVerificationActivity.V) {
                    bm.r(kfcVar);
                    kfcVar.run();
                    return;
                }
                return;
            case 24:
                mkc mkcVar = (mkc) this.b;
                String obj8 = mkcVar.L.getText().toString();
                nkc nkcVar = mkcVar.M;
                if (nkcVar.j1.getAdapter() == null) {
                    b2 = 0;
                } else {
                    b2 = nkcVar.j1.getAdapter().b();
                }
                nkcVar.B0(obj8);
                if (TextUtils.isEmpty(obj8) && (t3aVar = nkcVar.j1) != null) {
                    mf9 adapter = t3aVar.getAdapter();
                    gf9 gf9Var = nkcVar.l1;
                    if (adapter != gf9Var) {
                        t3a t3aVar2 = nkcVar.j1;
                        t3aVar2.X1 = false;
                        t3aVar2.Y1 = false;
                        t3aVar2.setAdapter(gf9Var);
                        t3a t3aVar3 = nkcVar.j1;
                        t3aVar3.X1 = true;
                        t3aVar3.Y1 = false;
                        if (b2 == 0) {
                            nkcVar.E0(0);
                        }
                    }
                }
                nkcVar.q1.setVisibility(0);
                return;
            case 25:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) this.b;
                if (usersSelectActivity.c.length() != 0) {
                    rkc rkcVar = usersSelectActivity.h;
                    boolean z9 = rkcVar.n;
                    if (!z9) {
                        usersSelectActivity.O = true;
                        usersSelectActivity.N = true;
                        if (!z9) {
                            rkcVar.n = true;
                            rkcVar.f();
                        }
                        usersSelectActivity.d.setFastScrollVisible(false);
                        usersSelectActivity.d.setVerticalScrollBarEnabled(true);
                        usersSelectActivity.f.d.setText(kh6.M0(2131747837, null));
                    }
                    usersSelectActivity.f.e(true, true);
                    usersSelectActivity.h.L(usersSelectActivity.c.getText().toString());
                    return;
                }
                usersSelectActivity.O = false;
                usersSelectActivity.N = false;
                rkc rkcVar2 = usersSelectActivity.h;
                if (rkcVar2.n) {
                    rkcVar2.n = false;
                    rkcVar2.f();
                }
                usersSelectActivity.h.L(null);
                usersSelectActivity.d.setFastScrollVisible(true);
                usersSelectActivity.d.setVerticalScrollBarEnabled(false);
                usersSelectActivity.f.d.setText(kh6.M0(2131747893, null));
                return;
            case 26:
                mwc mwcVar = (mwc) this.b;
                mwcVar.n = editable.toString();
                dwc dwcVar = mwcVar.L;
                if (dwcVar != null) {
                    dwcVar.invalidate();
                    return;
                }
                return;
            case 27:
                return;
            case 28:
                ((a3d) this.b).C0();
                return;
            default:
                final i3d i3dVar = (i3d) this.b;
                ArrayList arrayList3 = i3dVar.w;
                arrayList3.clear();
                final String trim3 = editable.toString().trim();
                Runnable runnable = i3dVar.L;
                if (runnable != null) {
                    bm.r(runnable);
                    i3dVar.L = null;
                }
                if (i3dVar.F != 0) {
                    i3dVar.getConnectionsManager().cancelRequest(i3dVar.F, true);
                    i3dVar.F = 0;
                }
                if (WalletEngine2.isValidRecipientAddress(trim3)) {
                    str4 = trim3;
                } else {
                    str4 = null;
                }
                i3dVar.y = str4;
                if (str4 == null && trim3 != null && trim3.length() <= 126) {
                    String lowerCase2 = trim3.toLowerCase(Locale.ROOT);
                    if (lowerCase2.matches("[a-z0-9_-]+(?:\\.[a-z0-9_-]+)*\\.ton")) {
                        str6 = lowerCase2;
                    }
                }
                i3dVar.E = str6;
                final int i16 = i3dVar.K + 1;
                i3dVar.K = i16;
                if (!TextUtils.isEmpty(trim3) && i3dVar.y == null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                i3dVar.M = z6;
                i3dVar.x.g(null, true, false, false, false, 0L, false, 0, i16);
                l61 l61Var = i3dVar.a0;
                if (l61Var != null) {
                    if (i3dVar.y != null) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    l61Var.setEnabled(z7);
                }
                if (!TextUtils.isEmpty(trim3) && i3dVar.y == null && i3dVar.E == null) {
                    i3dVar.j0(trim3);
                    Runnable runnable2 = new Runnable() {
                        @Override
                        public final void run() {
                            byte b3 = r4;
                            i3d i3dVar2 = i3dVar;
                            switch (b3) {
                                case 0:
                                    i3dVar2.g0(i16, trim3);
                                    return;
                                default:
                                    i3dVar2.L = null;
                                    p3a p3aVar = i3dVar2.x;
                                    int i17 = i16;
                                    p3aVar.h(trim3, true, false, false, false, false, 0L, false, 0, i17, 0L, new xkc(i3dVar2, i17, (byte) 7));
                                    return;
                            }
                        }
                    };
                    i3dVar.L = runnable2;
                    bm.g3(runnable2, 300L);
                } else {
                    arrayList3.clear();
                    i3dVar.a.h3.O(true);
                    final String str16 = i3dVar.E;
                    if (str16 != null) {
                        Runnable runnable3 = new Runnable() {
                            @Override
                            public final void run() {
                                byte b3 = r4;
                                i3d i3dVar2 = i3dVar;
                                switch (b3) {
                                    case 0:
                                        i3dVar2.g0(i16, str16);
                                        return;
                                    default:
                                        i3dVar2.L = null;
                                        p3a p3aVar = i3dVar2.x;
                                        int i17 = i16;
                                        p3aVar.h(str16, true, false, false, false, false, 0L, false, 0, i17, 0L, new xkc(i3dVar2, i17, (byte) 7));
                                        return;
                                }
                            }
                        };
                        i3dVar.L = runnable3;
                        bm.g3(runnable3, 300L);
                    }
                }
                i3dVar.p0(true);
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
                tl6 tl6Var = (tl6) obj;
                ql6 ql6Var = tl6Var.y;
                if (tl6Var.x) {
                    tl6Var.removeCallbacks(ql6Var);
                    ql6Var.run();
                    return;
                }
                return;
            case 1:
                rm6 rm6Var = (rm6) obj;
                em6 em6Var = rm6Var.u0;
                if (rm6Var.t0) {
                    rm6Var.removeCallbacks(em6Var);
                    em6Var.run();
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                return;
            case 7:
                b78 b78Var = (b78) obj;
                LinkedList linkedList = b78Var.W;
                LinkedList linkedList2 = b78Var.V;
                Drawable drawable = b78Var.a;
                if (drawable instanceof kn7) {
                    kn7 kn7Var = (kn7) drawable;
                    kn7Var.A = null;
                    kn7Var.z();
                    float f = kn7Var.f;
                    int i4 = 0;
                    boolean z2 = true;
                    if (i2 == 0 && i3 == 1) {
                        kn7Var.x(true);
                        z = true;
                    } else if (i2 == 1 && i3 == 0) {
                        kn7Var.y();
                        z = false;
                    } else {
                        z = false;
                        z2 = false;
                    }
                    if (z2) {
                        if (f >= 1.0f) {
                            b78Var.a(kn7Var);
                            return;
                        }
                        linkedList2.offer(new ox6(this, z, kn7Var, (byte) 8));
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
            case 8:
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
                return;
            case 11:
                SearchView searchView = (SearchView) obj;
                Editable text = searchView.G.getText();
                searchView.p0 = text;
                boolean isEmpty = TextUtils.isEmpty(text);
                searchView.u(!isEmpty);
                if (searchView.o0 && !searchView.h0 && isEmpty) {
                    searchView.L.setVisibility(8);
                } else {
                    i4 = 8;
                }
                searchView.N.setVisibility(i4);
                searchView.q();
                searchView.t();
                charSequence.toString();
                return;
            case 12:
            case 13:
            case 14:
            case 15:
                return;
            case 16:
                xta xtaVar = (xta) obj;
                xtaVar.s();
                searchListener = xtaVar.getSearchListener();
                if (searchListener != null) {
                    searchListener.l(xtaVar.s);
                    return;
                }
                return;
            case 17:
            case 18:
            case 19:
                return;
            case 20:
                mzb mzbVar = (mzb) obj;
                if (!mzbVar.G) {
                    mzbVar.Z(mzbVar.a.getText().toString(), false);
                    return;
                }
                return;
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
                return;
            case 27:
                ((ayc) obj).a(charSequence.toString());
                return;
            case 28:
            default:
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

    private final void f(int i, int i2, int i3, CharSequence charSequence) {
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
