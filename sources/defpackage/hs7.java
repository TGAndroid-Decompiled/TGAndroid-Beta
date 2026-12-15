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
public final class hs7 extends vy0 implements AdapterView.OnItemSelectedListener {
    public String A1;
    public final e B1;
    public final int C1;
    public final gs7 D1;
    public final View E1;
    public final gs7 F1;
    public final ImageView G1;
    public final yi2 H1;
    public final TextView I1;
    public final LinearLayout J1;
    public int K1;
    public final ny0 L1;
    public final TextView M1;
    public final RadialProgressView N1;
    public final FrameLayout O1;
    public final TextView P1;
    public String Q1;
    public int R1;
    public int S1;
    public boolean T1;
    public final LinearLayout h1;
    public final a38 i1;
    public final a38 j1;
    public final FrameLayout k1;
    public final View l1;
    public final o61 m1;
    public final a38 n1;
    public final b38 o1;
    public final id6 p1;
    public final ArrayList q1;
    public final HashMap r1;
    public final HashMap s1;
    public boolean t1;
    public boolean u1;
    public boolean v1;
    public boolean w1;
    public String x1;
    public boolean y1;
    public String z1;

    public hs7(org.telegram.ui.ActionBar.e r26, android.content.Context r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hs7.<init>(org.telegram.ui.ActionBar.e, android.content.Context):void");
    }

    public static String z0(LaunchActivity launchActivity, TLRPC.User user, String str) {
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
            cg4.g(e, true);
        }
        if (!str.startsWith("+")) {
            if (user != null && !TextUtils.isEmpty(user.phone)) {
                String str2 = user.phone;
                for (int i = 4; i >= 1; i--) {
                    String substring = str2.substring(0, i);
                    if (((String) hashMap.get(substring)) != null) {
                        return jo4.x("+", substring, str);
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
        ny0 ny0Var = this.L1;
        if (isEmpty) {
            ViewPropertyAnimator animate = ny0Var.animate();
            f73 f73Var = f73.f;
            animate.setInterpolator(f73Var).translationY(bm.M(30.0f)).setDuration(150L);
            this.P1.animate().setInterpolator(f73Var).translationX(-bm.M(30.0f)).setDuration(150L);
            this.D1.animate().setInterpolator(f73Var).translationX(-bm.M(30.0f)).setDuration(150L);
            return;
        }
        ny0Var.animate().setInterpolator(bm.H).translationY(0.0f).setDuration(350L).start();
        ViewPropertyAnimator animate2 = this.P1.animate();
        f73 f73Var2 = f73.f;
        animate2.setInterpolator(f73Var2).translationX(0.0f).setDuration(150L);
        this.D1.animate().setInterpolator(f73Var2).translationX(0.0f).setDuration(150L);
        this.L1.setText(charSequence);
    }

    public final void B0(java.lang.String r13, defpackage.x03 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hs7.B0(java.lang.String, x03):void");
    }

    public final void C0(String str, boolean z) {
        String country;
        this.x1 = str;
        this.y1 = z;
        if (!TextUtils.isEmpty(str)) {
            TLRPC.User f = ilc.h(this.a).f();
            if (this.x1.startsWith("+")) {
                this.D1.setText(this.x1.substring(1));
            } else if (!this.y1 && f != null && !TextUtils.isEmpty(f.phone)) {
                String str2 = f.phone;
                int i = 4;
                while (true) {
                    if (i >= 1) {
                        List list = (List) this.r1.get(str2.substring(0, i));
                        if (list != null && list.size() > 0) {
                            String str3 = ((x03) list.get(0)).c;
                            this.D1.setText(str3);
                            if (str3.endsWith("0") && this.x1.startsWith("0")) {
                                this.x1 = this.x1.substring(1);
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
                        this.D1.setText(country);
                        if (country.endsWith("0") && this.x1.startsWith("0")) {
                            this.x1 = this.x1.substring(1);
                        }
                    }
                }
                this.F1.setText(this.x1);
            } else {
                this.D1.setText(this.x1);
            }
            this.x1 = null;
        }
    }

    public final void D0(boolean z) {
        float f;
        ViewPropertyAnimator animate = this.J1.animate();
        float f2 = 0.0f;
        if (z) {
            f = -bm.M(21.33f);
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator translationY = animate.translationY(f);
        f73 f73Var = f73.h;
        ft8.u(translationY, f73Var, 420L);
        ViewPropertyAnimator animate2 = this.k1.animate();
        if (z) {
            f2 = -bm.M(10.665f);
        }
        animate2.translationY(f2).setInterpolator(f73Var).setDuration(420L).start();
    }

    public final void E0(boolean z) {
        int i;
        float f;
        int i2;
        float f2;
        float f3;
        float f4;
        boolean z2 = this.H1.a.q;
        final boolean z3 = !z2;
        float f5 = 0.0f;
        int i3 = 0;
        o61 o61Var = this.m1;
        if (z) {
            o61Var.setVisibility(0);
            ViewPropertyAnimator animate = this.m1.animate();
            if (!z2) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f3);
            f73 f73Var = f73.h;
            alpha.setInterpolator(f73Var).setDuration(420L).withEndAction(new Runnable(this) {
                public final hs7 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z4 = z3;
                    hs7 hs7Var = this.b;
                    switch (b) {
                        case 0:
                            if (!z4) {
                                hs7Var.m1.setVisibility(4);
                                return;
                            }
                            return;
                        case 1:
                            if (!z4) {
                                hs7Var.l1.setVisibility(4);
                                return;
                            }
                            return;
                        default:
                            if (z4) {
                                hs7Var.n1.setVisibility(4);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            this.l1.setVisibility(0);
            ViewPropertyAnimator animate2 = this.l1.animate();
            if (!z2) {
                f4 = 1.0f;
            } else {
                f4 = 0.0f;
            }
            animate2.alpha(f4).setInterpolator(f73Var).setDuration(420L).withEndAction(new Runnable(this) {
                public final hs7 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z4 = z3;
                    hs7 hs7Var = this.b;
                    switch (b) {
                        case 0:
                            if (!z4) {
                                hs7Var.m1.setVisibility(4);
                                return;
                            }
                            return;
                        case 1:
                            if (!z4) {
                                hs7Var.l1.setVisibility(4);
                                return;
                            }
                            return;
                        default:
                            if (z4) {
                                hs7Var.n1.setVisibility(4);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            this.n1.setVisibility(0);
            ViewPropertyAnimator animate3 = this.n1.animate();
            if (z2) {
                f5 = 1.0f;
            }
            animate3.alpha(f5).setInterpolator(f73Var).setDuration(420L).withEndAction(new Runnable(this) {
                public final hs7 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r3;
                    boolean z4 = z3;
                    hs7 hs7Var = this.b;
                    switch (b) {
                        case 0:
                            if (!z4) {
                                hs7Var.m1.setVisibility(4);
                                return;
                            }
                            return;
                        case 1:
                            if (!z4) {
                                hs7Var.l1.setVisibility(4);
                                return;
                            }
                            return;
                        default:
                            if (z4) {
                                hs7Var.n1.setVisibility(4);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            return;
        }
        o61Var.animate().cancel();
        if (!z2) {
            i = 0;
        } else {
            i = 4;
        }
        this.m1.setVisibility(i);
        if (!z2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.m1.setAlpha(f);
        this.l1.animate().cancel();
        if (!z2) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        this.l1.setVisibility(i2);
        if (!z2) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        this.l1.setAlpha(f2);
        this.n1.animate().cancel();
        if (!z2) {
            i3 = 4;
        }
        this.n1.setVisibility(i3);
        if (z2) {
            f5 = 1.0f;
        }
        this.n1.setAlpha(f5);
    }

    public final void F0(String str) {
        if (this.R1 >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.R1, true);
            this.R1 = -1;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        id6 id6Var = this.p1;
        ImageView imageView = this.G1;
        if (isEmpty) {
            ft8.u(imageView.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f), f73.h, 420L);
            id6Var.setText("");
            D0(true);
            return;
        }
        ft8.u(imageView.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f), f73.h, 420L);
        imageView.setImageDrawable(new nk2(bm.M(30.0f), bm.M(3.0f), gyb.u0(gyb.g5, this.H0)));
        id6Var.setText("");
        D0(true);
        o85 o85Var = new o85(this, str, (byte) 13);
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) by2.r(this.a).l0.get(yf8.i(str, false));
        if (tL_contact != null) {
            TLRPC.User X1 = oj7.s1(this.a).X1(Long.valueOf(tL_contact.user_id));
            if (X1 != null) {
                o85Var.a(X1);
                return;
            } else {
                cm7.a0(this.a).a.b(new ij7(this, tL_contact, o85Var, (byte) 10));
                return;
            }
        }
        TLRPC.TL_contacts_resolvePhone tL_contacts_resolvePhone = new TLRPC.TL_contacts_resolvePhone();
        tL_contacts_resolvePhone.phone = yf8.i(str, false);
        this.R1 = ConnectionsManager.getInstance(this.a).sendRequest(tL_contacts_resolvePhone, new fs7(this, o85Var, (byte) 0));
    }

    public final void G0() {
        String replaceAll = (this.D1.getText().toString() + this.F1.getText().toString()).replaceAll("[^\\d]+", "");
        boolean z = false;
        for (int min = Math.min(3, replaceAll.length()); min >= 0; min--) {
            String substring = replaceAll.substring(0, min);
            List list = (List) this.r1.get(substring);
            if (list != null && !list.isEmpty()) {
                List list2 = (List) this.s1.get(substring);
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
        String str = this.Q1;
        if (!z) {
            if (!TextUtils.isEmpty(str)) {
                this.Q1 = null;
                F0(null);
            }
        } else if (!TextUtils.equals(str, replaceAll)) {
            this.Q1 = replaceAll;
            F0(replaceAll);
        }
    }

    @Override
    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        int i = gyb.A6;
        arrayList.add(new kzb(this.i1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        arrayList.add(new kzb(this.j1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        int i2 = gyb.e6;
        arrayList.add(new kzb(this.D1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i2));
        int i3 = gyb.f6;
        arrayList.add(new kzb(this.D1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i3));
        arrayList.add(new kzb(this.F1, 8388608, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.B6));
        arrayList.add(new kzb(this.F1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i2));
        arrayList.add(new kzb(this.F1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i3));
        return arrayList;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        bm.g3(new bs7(this, (byte) 0), 50L);
    }

    @Override
    public final void l0() {
        int themedColor;
        super.l0();
        try {
            RadialProgressView radialProgressView = this.N1;
            e eVar = this.B1;
            if (radialProgressView != null && eVar != null) {
                radialProgressView.setProgressColor(eVar.getThemedColor(gyb.Bi));
            }
            FrameLayout frameLayout = this.O1;
            if (frameLayout != null && eVar != null && ((themedColor = eVar.getThemedColor(gyb.xi)) != this.S1 || this.T1 != gyb.I.o())) {
                this.T1 = gyb.I.o();
                this.S1 = themedColor;
                gyb.F1(frameLayout.getBackground(), themedColor, false);
                gyb.F1(frameLayout.getBackground(), yxb.b(themedColor), true);
                frameLayout.invalidate();
            }
            ImageView imageView = this.G1;
            if (imageView != null && (imageView.getDrawable() instanceof nk2)) {
                ((nk2) imageView.getDrawable()).b(gyb.u0(gyb.g5, this.H0));
                imageView.invalidate();
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        if (this.v1) {
            this.v1 = false;
            return;
        }
        this.t1 = true;
        this.D1.setText(((x03) this.q1.get(i)).c);
        this.t1 = false;
    }

    @Override
    public final void show() {
        super.show();
        this.i1.getEditText().requestFocus();
        this.i1.getEditText().setSelection(this.i1.getEditText().length());
        bm.g3(new bs7(this, (byte) 1), 50L);
    }

    @Override
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.y7));
        hashSet.add(Integer.valueOf(gyb.x7));
        hashSet.add(Integer.valueOf(gyb.f6));
        hashSet.add(Integer.valueOf(gyb.B6));
    }

    public final void y0() {
        String str;
        this.w1 = true;
        bm.W3(this.M1, false, 0.5f, true, true);
        bm.W3(this.N1, true, 0.5f, true, true);
        String str2 = "+" + this.D1.getText().toString() + this.F1.getText().toString();
        String obj = this.i1.getEditText().getText().toString();
        String obj2 = this.j1.getEditText().getText().toString();
        a38 a38Var = this.n1;
        if (a38Var.getVisibility() == 0) {
            str = a38Var.getEditText().getText().toString();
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
        ConnectionsManager.getInstance(this.a).bindRequestToGuid(ConnectionsManager.getInstance(this.a).sendRequest(tL_contacts_importContacts, new zc5(this, tL_inputPhoneContact, tL_contacts_importContacts, (byte) 23), 2), this.C1);
        if (this.H1.a.q) {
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
