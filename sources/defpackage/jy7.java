package defpackage;

import android.content.ContentProviderOperation;
import android.content.Context;
import android.content.OperationApplicationException;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.RemoteException;
import android.provider.ContactsContract;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.LaunchActivity;
public final class jy7 extends jz0 implements AdapterView.OnItemSelectedListener {
    public String A1;
    public boolean B1;
    public String C1;
    public String D1;
    public final e E1;
    public final int F1;
    public final iy7 G1;
    public final View H1;
    public final iy7 I1;
    public final ImageView J1;
    public final ck2 K1;
    public final TextView L1;
    public final LinearLayout M1;
    public int N1;
    public final bz0 O1;
    public final TextView P1;
    public final RadialProgressView Q1;
    public final FrameLayout R1;
    public final TextView S1;
    public String T1;
    public int U1;
    public int V1;
    public boolean W1;
    public final LinearLayout k1;
    public final k98 l1;
    public final k98 m1;
    public final FrameLayout n1;
    public final View o1;
    public final f71 p1;
    public final k98 q1;
    public final l98 r1;
    public final mi6 s1;
    public final ArrayList t1;
    public final HashMap u1;
    public final HashMap v1;
    public boolean w1;
    public boolean x1;
    public boolean y1;
    public boolean z1;

    public jy7(org.telegram.ui.ActionBar.e r26, android.content.Context r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jy7.<init>(org.telegram.ui.ActionBar.e, android.content.Context):void");
    }

    public static String y0(LaunchActivity launchActivity, TLRPC.User user, String str) {
        HashMap hashMap = new HashMap();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(launchActivity.getResources().getAssets().open("countries.txt")));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                String[] split = readLine.split(";");
                hashMap.put(split[0], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            pj4.g(e, true);
        }
        if (!str.startsWith("+")) {
            if (user != null && !TextUtils.isEmpty(user.phone)) {
                String str2 = user.phone;
                for (int i = 4; i >= 1; i--) {
                    String substring = str2.substring(0, i);
                    if (((String) hashMap.get(substring)) != null) {
                        return ny6.m("+", substring, str);
                    }
                }
            } else {
                return "+".concat(str);
            }
        }
        return str;
    }

    public final void A0(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        bz0 bz0Var = this.O1;
        if (isEmpty) {
            ViewPropertyAnimator animate = bz0Var.animate();
            i83 i83Var = i83.f;
            animate.setInterpolator(i83Var).translationY(cm.M(30.0f)).setDuration(150L);
            this.S1.animate().setInterpolator(i83Var).translationX(-cm.M(30.0f)).setDuration(150L);
            this.G1.animate().setInterpolator(i83Var).translationX(-cm.M(30.0f)).setDuration(150L);
            return;
        }
        bz0Var.animate().setInterpolator(cm.H).translationY(0.0f).setDuration(350L).start();
        ViewPropertyAnimator animate2 = this.S1.animate();
        i83 i83Var2 = i83.f;
        animate2.setInterpolator(i83Var2).translationX(0.0f).setDuration(150L);
        this.G1.animate().setInterpolator(i83Var2).translationX(0.0f).setDuration(150L);
        this.O1.setText(charSequence);
    }

    public final void B0(java.lang.String r13, defpackage.c23 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jy7.B0(java.lang.String, c23):void");
    }

    public final void C0(String str, boolean z) {
        String country;
        this.A1 = str;
        this.B1 = z;
        if (!TextUtils.isEmpty(str)) {
            TLRPC.User f = ztc.h(this.a).f();
            if (this.A1.startsWith("+")) {
                this.G1.setText(this.A1.substring(1));
            } else if (!this.B1 && f != null && !TextUtils.isEmpty(f.phone)) {
                String str2 = f.phone;
                int i = 4;
                while (true) {
                    if (i >= 1) {
                        List list = (List) this.u1.get(str2.substring(0, i));
                        if (list != null && list.size() > 0) {
                            String str3 = ((c23) list.get(0)).c;
                            this.G1.setText(str3);
                            if (str3.endsWith("0") && this.A1.startsWith("0")) {
                                this.A1 = this.A1.substring(1);
                            }
                        } else {
                            i--;
                        }
                    } else {
                        Context context = a.b;
                        if (context != null) {
                            country = ((TelephonyManager) context.getSystemService(TelephonyManager.class)).getSimCountryIso().toUpperCase(Locale.US);
                        } else {
                            country = Locale.getDefault().getCountry();
                        }
                        this.G1.setText(country);
                        if (country.endsWith("0") && this.A1.startsWith("0")) {
                            this.A1 = this.A1.substring(1);
                        }
                    }
                }
                this.I1.setText(this.A1);
            } else {
                this.G1.setText(this.A1);
            }
            this.A1 = null;
        }
    }

    public final void D0(boolean z) {
        float f;
        ViewPropertyAnimator animate = this.M1.animate();
        float f2 = 0.0f;
        if (z) {
            f = -cm.M(21.33f);
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator translationY = animate.translationY(f);
        i83 i83Var = i83.h;
        wz8.u(translationY, i83Var, 420L);
        ViewPropertyAnimator animate2 = this.n1.animate();
        if (z) {
            f2 = -cm.M(10.665f);
        }
        animate2.translationY(f2).setInterpolator(i83Var).setDuration(420L).start();
    }

    public final void E0(boolean z) {
        int i;
        float f;
        int i2;
        float f2;
        float f3;
        float f4;
        boolean z2 = this.K1.a.q;
        final boolean z3 = !z2;
        float f5 = 0.0f;
        int i3 = 0;
        f71 f71Var = this.p1;
        if (z) {
            f71Var.setVisibility(0);
            ViewPropertyAnimator animate = this.p1.animate();
            if (!z2) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f3);
            i83 i83Var = i83.h;
            alpha.setInterpolator(i83Var).setDuration(420L).withEndAction(new Runnable(this) {
                public final jy7 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z4 = z3;
                    jy7 jy7Var = this.b;
                    switch (b) {
                        case 0:
                            if (!z4) {
                                jy7Var.p1.setVisibility(4);
                                return;
                            }
                            return;
                        case 1:
                            if (!z4) {
                                jy7Var.o1.setVisibility(4);
                                return;
                            }
                            return;
                        default:
                            if (z4) {
                                jy7Var.q1.setVisibility(4);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            this.o1.setVisibility(0);
            ViewPropertyAnimator animate2 = this.o1.animate();
            if (!z2) {
                f4 = 1.0f;
            } else {
                f4 = 0.0f;
            }
            animate2.alpha(f4).setInterpolator(i83Var).setDuration(420L).withEndAction(new Runnable(this) {
                public final jy7 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z4 = z3;
                    jy7 jy7Var = this.b;
                    switch (b) {
                        case 0:
                            if (!z4) {
                                jy7Var.p1.setVisibility(4);
                                return;
                            }
                            return;
                        case 1:
                            if (!z4) {
                                jy7Var.o1.setVisibility(4);
                                return;
                            }
                            return;
                        default:
                            if (z4) {
                                jy7Var.q1.setVisibility(4);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            this.q1.setVisibility(0);
            ViewPropertyAnimator animate3 = this.q1.animate();
            if (z2) {
                f5 = 1.0f;
            }
            animate3.alpha(f5).setInterpolator(i83Var).setDuration(420L).withEndAction(new Runnable(this) {
                public final jy7 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z4 = z3;
                    jy7 jy7Var = this.b;
                    switch (b) {
                        case 0:
                            if (!z4) {
                                jy7Var.p1.setVisibility(4);
                                return;
                            }
                            return;
                        case 1:
                            if (!z4) {
                                jy7Var.o1.setVisibility(4);
                                return;
                            }
                            return;
                        default:
                            if (z4) {
                                jy7Var.q1.setVisibility(4);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            return;
        }
        f71Var.animate().cancel();
        if (!z2) {
            i = 0;
        } else {
            i = 4;
        }
        this.p1.setVisibility(i);
        if (!z2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.p1.setAlpha(f);
        this.o1.animate().cancel();
        if (!z2) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        this.o1.setVisibility(i2);
        if (!z2) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        this.o1.setAlpha(f2);
        this.q1.animate().cancel();
        if (!z2) {
            i3 = 4;
        }
        this.q1.setVisibility(i3);
        if (z2) {
            f5 = 1.0f;
        }
        this.q1.setAlpha(f5);
    }

    public final void F0(String str) {
        if (this.U1 >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.U1, true);
            this.U1 = -1;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        mi6 mi6Var = this.s1;
        ImageView imageView = this.J1;
        if (isEmpty) {
            wz8.u(imageView.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f), i83.h, 420L);
            mi6Var.setText("");
            D0(true);
            return;
        }
        wz8.u(imageView.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f), i83.h, 420L);
        imageView.setImageDrawable(new ql2(cm.M(30.0f), cm.M(3.0f), j6c.u0(j6c.g5, this.K0)));
        mi6Var.setText("");
        D0(true);
        cd5 cd5Var = new cd5(this, str, (byte) 13);
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) gz2.r(this.a).o0.get(om8.i(str, false));
        if (tL_contact != null) {
            TLRPC.User X1 = ep7.s1(this.a).X1(Long.valueOf(tL_contact.user_id));
            if (X1 != null) {
                cd5Var.a(X1);
                return;
            } else {
                sr7.a0(this.a).a.b(new ln7(this, tL_contact, cd5Var, (byte) 11));
                return;
            }
        }
        TLRPC.TL_contacts_resolvePhone tL_contacts_resolvePhone = new TLRPC.TL_contacts_resolvePhone();
        tL_contacts_resolvePhone.phone = om8.i(str, false);
        this.U1 = ConnectionsManager.getInstance(this.a).sendRequest(tL_contacts_resolvePhone, new ym7(this, cd5Var, (byte) 1));
    }

    public final void G0() {
        String replaceAll = (this.G1.getText().toString() + this.I1.getText().toString()).replaceAll("[^\\d]+", "");
        boolean z = false;
        for (int min = Math.min(3, replaceAll.length()); min >= 0; min--) {
            String substring = replaceAll.substring(0, min);
            List list = (List) this.u1.get(substring);
            if (list != null && !list.isEmpty()) {
                List list2 = (List) this.v1.get(substring);
                if (list2 != null && !list2.isEmpty()) {
                    Iterator it = list2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (replaceAll.length() - min >= ((String) it.next()).replace(" ", "").length()) {
                            z = true;
                            break;
                        }
                    }
                }
            }
            if (z) {
                break;
            }
        }
        String str = this.T1;
        if (!z) {
            if (!TextUtils.isEmpty(str)) {
                this.T1 = null;
                F0(null);
            }
        } else if (!TextUtils.equals(str, replaceAll)) {
            this.T1 = replaceAll;
            F0(replaceAll);
        }
    }

    @Override
    public final ArrayList N() {
        ArrayList arrayList = new ArrayList();
        int i = j6c.A6;
        arrayList.add(new o7c(this.l1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.m1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        int i2 = j6c.e6;
        arrayList.add(new o7c(this.G1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i2));
        int i3 = j6c.f6;
        arrayList.add(new o7c(this.G1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i3));
        arrayList.add(new o7c(this.I1, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.B6));
        arrayList.add(new o7c(this.I1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c(this.I1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i3));
        return arrayList;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        cm.g3(new ey7(this, (byte) 0), 50L);
    }

    @Override
    public final void k0() {
        int themedColor;
        super.k0();
        try {
            RadialProgressView radialProgressView = this.Q1;
            e eVar = this.E1;
            if (radialProgressView != null && eVar != null) {
                radialProgressView.setProgressColor(eVar.getThemedColor(j6c.Bi));
            }
            FrameLayout frameLayout = this.R1;
            if (frameLayout != null && eVar != null && ((themedColor = eVar.getThemedColor(j6c.xi)) != this.V1 || this.W1 != j6c.I.o())) {
                this.W1 = j6c.I.o();
                this.V1 = themedColor;
                j6c.F1(frameLayout.getBackground(), themedColor, false);
                j6c.F1(frameLayout.getBackground(), b6c.b(themedColor), true);
                frameLayout.invalidate();
            }
            ImageView imageView = this.J1;
            if (imageView != null && (imageView.getDrawable() instanceof ql2)) {
                ((ql2) imageView.getDrawable()).b(j6c.u0(j6c.g5, this.K0));
                imageView.invalidate();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        if (this.y1) {
            this.y1 = false;
            return;
        }
        this.w1 = true;
        this.G1.setText(((c23) this.t1.get(i)).c);
        this.w1 = false;
    }

    @Override
    public final void show() {
        super.show();
        this.l1.getEditText().requestFocus();
        this.l1.getEditText().setSelection(this.l1.getEditText().length());
        cm.g3(new ey7(this, (byte) 1), 50L);
    }

    @Override
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.y7));
        hashSet.add(Integer.valueOf(j6c.x7));
        hashSet.add(Integer.valueOf(j6c.f6));
        hashSet.add(Integer.valueOf(j6c.B6));
    }

    public final void x0() {
        String str;
        this.z1 = true;
        cm.W3(this.P1, false, 0.5f, true, true);
        cm.W3(this.Q1, true, 0.5f, true, true);
        String str2 = "+" + this.G1.getText().toString() + this.I1.getText().toString();
        String obj = this.l1.getEditText().getText().toString();
        String obj2 = this.m1.getEditText().getText().toString();
        k98 k98Var = this.q1;
        if (k98Var.getVisibility() == 0) {
            str = k98Var.getEditText().getText().toString();
        } else {
            str = "";
        }
        TLRPC.TL_contacts_importContacts tL_contacts_importContacts = new TLRPC.TL_contacts_importContacts();
        TLRPC.TL_inputPhoneContact tL_inputPhoneContact = new TLRPC.TL_inputPhoneContact();
        tL_inputPhoneContact.first_name = obj;
        tL_inputPhoneContact.last_name = obj2;
        tL_inputPhoneContact.phone = str2;
        if (!TextUtils.isEmpty(str)) {
            tL_inputPhoneContact.flags |= 1;
            TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
            tL_inputPhoneContact.note = tL_textWithEntities;
            tL_textWithEntities.text = str;
        }
        tL_contacts_importContacts.contacts.add(tL_inputPhoneContact);
        ConnectionsManager.getInstance(this.a).bindRequestToGuid(ConnectionsManager.getInstance(this.a).sendRequest(tL_contacts_importContacts, new sh5(this, tL_inputPhoneContact, tL_contacts_importContacts, (byte) 26), 2), this.F1);
        if (this.K1.a.q) {
            Context context = getContext();
            ArrayList<ContentProviderOperation> arrayList = new ArrayList<>();
            ContentProviderOperation.Builder newInsert = ContentProviderOperation.newInsert(ContactsContract.RawContacts.CONTENT_URI);
            newInsert.withValue("account_type", null);
            newInsert.withValue("account_name", null);
            arrayList.add(newInsert.build());
            Uri uri = ContactsContract.Data.CONTENT_URI;
            ContentProviderOperation.Builder withValue = ContentProviderOperation.newInsert(uri).withValueBackReference("raw_contact_id", 0).withValue("mimetype", "vnd.android.cursor.item/name");
            if (!TextUtils.isEmpty(obj)) {
                withValue = withValue.withValue("data2", obj);
            }
            if (!TextUtils.isEmpty(obj2)) {
                withValue = withValue.withValue("data2", obj2);
            }
            arrayList.add(withValue.build());
            if (!str2.isEmpty()) {
                arrayList.add(ContentProviderOperation.newInsert(uri).withValueBackReference("raw_contact_id", 0).withValue("mimetype", "vnd.android.cursor.item/phone_v2").withValue("data1", str2).withValue("data2", 2).build());
            }
            try {
                context.getContentResolver().applyBatch("com.android.contacts", arrayList);
            } catch (OperationApplicationException | RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
