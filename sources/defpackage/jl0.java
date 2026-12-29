package defpackage;

import android.content.ContentValues;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Parcelable;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class jl0 implements DialogInterface.OnClickListener {
    public final byte a;
    public final Object b;

    public jl0(kl0 kl0Var) {
        this.a = (byte) 0;
        this.b = new WeakReference(kl0Var);
    }

    public static void a(String str, ContentValues contentValues) {
        if (str.startsWith("X-")) {
            contentValues.put("data2", (Integer) 0);
            contentValues.put("data3", str.substring(2));
        } else if ("PREF".equalsIgnoreCase(str)) {
            contentValues.put("data2", (Integer) 12);
        } else if ("HOME".equalsIgnoreCase(str)) {
            contentValues.put("data2", (Integer) 1);
        } else if (!"MOBILE".equalsIgnoreCase(str) && !"CELL".equalsIgnoreCase(str)) {
            if ("OTHER".equalsIgnoreCase(str)) {
                contentValues.put("data2", (Integer) 7);
            } else if ("WORK".equalsIgnoreCase(str)) {
                contentValues.put("data2", (Integer) 3);
            } else if (!"RADIO".equalsIgnoreCase(str) && !"VOICE".equalsIgnoreCase(str)) {
                if ("PAGER".equalsIgnoreCase(str)) {
                    contentValues.put("data2", (Integer) 6);
                } else if ("CALLBACK".equalsIgnoreCase(str)) {
                    contentValues.put("data2", (Integer) 8);
                } else if ("CAR".equalsIgnoreCase(str)) {
                    contentValues.put("data2", (Integer) 9);
                } else if ("ASSISTANT".equalsIgnoreCase(str)) {
                    contentValues.put("data2", (Integer) 19);
                } else if ("MMS".equalsIgnoreCase(str)) {
                    contentValues.put("data2", (Integer) 20);
                } else if (str.startsWith("FAX")) {
                    contentValues.put("data2", (Integer) 4);
                } else {
                    contentValues.put("data2", (Integer) 0);
                    contentValues.put("data3", str);
                }
            } else {
                contentValues.put("data2", (Integer) 14);
            }
        } else {
            contentValues.put("data2", (Integer) 2);
        }
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        Intent intent;
        Intent intent2;
        Integer num;
        ArrayList<? extends Parcelable> arrayList;
        Integer num2;
        Integer num3;
        Integer num4;
        Integer num5;
        String str;
        String str2;
        ArrayList arrayList2;
        String str3;
        Integer num6;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                WeakReference weakReference = (WeakReference) obj;
                if (weakReference.get() != null) {
                    ((kl0) weakReference.get()).e(true);
                    return;
                }
                return;
            case 1:
                ((wm4) obj).G0.e(true);
                return;
            default:
                Integer num7 = 7;
                Integer num8 = 5;
                Integer num9 = 4;
                Integer num10 = 6;
                rh8 rh8Var = (rh8) obj;
                ArrayList arrayList3 = rh8Var.F1;
                ArrayList arrayList4 = rh8Var.E1;
                Integer num11 = 0;
                if (i == 0) {
                    intent = new Intent("android.intent.action.INSERT");
                    intent.setType("vnd.android.cursor.dir/raw_contact");
                } else if (i == 1) {
                    intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                    intent.setType("vnd.android.cursor.item/contact");
                } else {
                    intent = null;
                }
                TLRPC.TL_userContact_old2 tL_userContact_old2 = rh8Var.G1;
                intent.putExtra("name", jx2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name));
                ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
                int i2 = 0;
                while (true) {
                    String str4 = "data1";
                    rh8 rh8Var2 = rh8Var;
                    String str5 = "mimetype";
                    if (i2 < arrayList3.size()) {
                        mm mmVar = (mm) arrayList3.get(i2);
                        int i3 = i2;
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                        contentValues.put("data1", mmVar.c(false));
                        a(mmVar.a(false), contentValues);
                        arrayList5.add(contentValues);
                        i2 = i3 + 1;
                        rh8Var = rh8Var2;
                        arrayList3 = arrayList3;
                    } else {
                        int i4 = 0;
                        boolean z = false;
                        while (i4 < arrayList4.size()) {
                            mm mmVar2 = (mm) arrayList4.get(i4);
                            int i5 = i4;
                            int i6 = mmVar2.c;
                            boolean z2 = z;
                            if (i6 == 1) {
                                ContentValues contentValues2 = new ContentValues();
                                contentValues2.put(str5, "vnd.android.cursor.item/email_v2");
                                intent2 = intent;
                                contentValues2.put(str4, mmVar2.c(false));
                                a(mmVar2.a(false), contentValues2);
                                arrayList5.add(contentValues2);
                                str = str5;
                                num = num7;
                                num5 = num11;
                                num3 = num8;
                                num4 = num9;
                                str2 = str4;
                                num2 = num10;
                                arrayList = arrayList5;
                                arrayList2 = arrayList4;
                            } else {
                                intent2 = intent;
                                ArrayList arrayList6 = arrayList4;
                                ArrayList<? extends Parcelable> arrayList7 = arrayList5;
                                num = num7;
                                if (i6 == 3) {
                                    ContentValues contentValues3 = new ContentValues();
                                    contentValues3.put(str5, "vnd.android.cursor.item/website");
                                    String str6 = str5;
                                    contentValues3.put(str4, mmVar2.c(false));
                                    String a = mmVar2.a(false);
                                    if (a.startsWith("X-")) {
                                        contentValues3.put("data2", num11);
                                        contentValues3.put("data3", a.substring(2));
                                    } else if ("HOMEPAGE".equalsIgnoreCase(a)) {
                                        contentValues3.put("data2", (Integer) 1);
                                    } else if ("BLOG".equalsIgnoreCase(a)) {
                                        contentValues3.put("data2", (Integer) 2);
                                    } else if ("PROFILE".equalsIgnoreCase(a)) {
                                        contentValues3.put("data2", (Integer) 3);
                                    } else if ("HOME".equalsIgnoreCase(a)) {
                                        contentValues3.put("data2", num9);
                                    } else if ("WORK".equalsIgnoreCase(a)) {
                                        contentValues3.put("data2", num8);
                                    } else if ("FTP".equalsIgnoreCase(a)) {
                                        contentValues3.put("data2", num10);
                                    } else {
                                        if ("OTHER".equalsIgnoreCase(a)) {
                                            num6 = num;
                                            contentValues3.put("data2", num6);
                                        } else {
                                            num6 = num;
                                            contentValues3.put("data2", num11);
                                            contentValues3.put("data3", a);
                                        }
                                        arrayList = arrayList7;
                                        arrayList.add(contentValues3);
                                        num = num6;
                                        num5 = num11;
                                        num4 = num9;
                                        str2 = str4;
                                        num2 = num10;
                                        arrayList2 = arrayList6;
                                        str = str6;
                                        num3 = num8;
                                    }
                                    arrayList = arrayList7;
                                    num6 = num;
                                    arrayList.add(contentValues3);
                                    num = num6;
                                    num5 = num11;
                                    num4 = num9;
                                    str2 = str4;
                                    num2 = num10;
                                    arrayList2 = arrayList6;
                                    str = str6;
                                    num3 = num8;
                                } else {
                                    String str7 = str5;
                                    arrayList = arrayList7;
                                    if (i6 == 4) {
                                        ContentValues contentValues4 = new ContentValues();
                                        contentValues4.put(str7, "vnd.android.cursor.item/note");
                                        contentValues4.put(str4, mmVar2.c(false));
                                        arrayList.add(contentValues4);
                                        str = str7;
                                        num5 = num11;
                                        num3 = num8;
                                        num4 = num9;
                                        str2 = str4;
                                        num2 = num10;
                                    } else {
                                        num2 = num10;
                                        if (i6 == 5) {
                                            ContentValues contentValues5 = new ContentValues();
                                            contentValues5.put(str7, "vnd.android.cursor.item/contact_event");
                                            contentValues5.put(str4, mmVar2.c(false));
                                            contentValues5.put("data2", (Integer) 3);
                                            arrayList.add(contentValues5);
                                            num5 = num11;
                                            num3 = num8;
                                            num4 = num9;
                                            str2 = str4;
                                            str = str7;
                                        } else {
                                            num3 = num8;
                                            num4 = num9;
                                            num5 = num11;
                                            if (i6 == 2) {
                                                ContentValues contentValues6 = new ContentValues();
                                                contentValues6.put(str7, "vnd.android.cursor.item/postal-address_v2");
                                                String[] b2 = mmVar2.b();
                                                String str8 = str4;
                                                if (b2.length > 0) {
                                                    contentValues6.put("data5", b2[0]);
                                                }
                                                if (b2.length > 1) {
                                                    contentValues6.put("data6", b2[1]);
                                                }
                                                if (b2.length > 2) {
                                                    contentValues6.put("data4", b2[2]);
                                                }
                                                if (b2.length > 3) {
                                                    contentValues6.put("data7", b2[3]);
                                                }
                                                if (b2.length > 4) {
                                                    contentValues6.put("data8", b2[4]);
                                                }
                                                if (b2.length > 5) {
                                                    contentValues6.put("data9", b2[5]);
                                                }
                                                if (b2.length > 6) {
                                                    contentValues6.put("data10", b2[6]);
                                                }
                                                String a2 = mmVar2.a(false);
                                                if ("HOME".equalsIgnoreCase(a2)) {
                                                    contentValues6.put("data2", (Integer) 1);
                                                } else if ("WORK".equalsIgnoreCase(a2)) {
                                                    contentValues6.put("data2", (Integer) 2);
                                                } else if ("OTHER".equalsIgnoreCase(a2)) {
                                                    contentValues6.put("data2", (Integer) 3);
                                                }
                                                arrayList.add(contentValues6);
                                                str = str7;
                                                arrayList2 = arrayList6;
                                                str2 = str8;
                                            } else {
                                                String str9 = str4;
                                                if (i6 == 20) {
                                                    ContentValues contentValues7 = new ContentValues();
                                                    contentValues7.put(str7, "vnd.android.cursor.item/im");
                                                    String a3 = mmVar2.a(true);
                                                    String a4 = mmVar2.a(false);
                                                    str = str7;
                                                    str2 = str9;
                                                    contentValues7.put(str2, mmVar2.c(false));
                                                    if ("AIM".equalsIgnoreCase(a3)) {
                                                        contentValues7.put("data5", num5);
                                                    } else if ("MSN".equalsIgnoreCase(a3)) {
                                                        contentValues7.put("data5", (Integer) 1);
                                                    } else if ("YAHOO".equalsIgnoreCase(a3)) {
                                                        contentValues7.put("data5", (Integer) 2);
                                                    } else if ("SKYPE".equalsIgnoreCase(a3)) {
                                                        contentValues7.put("data5", (Integer) 3);
                                                    } else if ("QQ".equalsIgnoreCase(a3)) {
                                                        contentValues7.put("data5", num4);
                                                    } else if ("GOOGLE-TALK".equalsIgnoreCase(a3)) {
                                                        contentValues7.put("data5", num3);
                                                    } else if ("ICQ".equalsIgnoreCase(a3)) {
                                                        contentValues7.put("data5", num2);
                                                    } else if ("JABBER".equalsIgnoreCase(a3)) {
                                                        contentValues7.put("data5", num);
                                                    } else if ("NETMEETING".equalsIgnoreCase(a3)) {
                                                        contentValues7.put("data5", (Integer) 8);
                                                    } else {
                                                        contentValues7.put("data5", (Integer) (-1));
                                                        contentValues7.put("data6", mmVar2.a(true));
                                                    }
                                                    if ("HOME".equalsIgnoreCase(a4)) {
                                                        contentValues7.put("data2", (Integer) 1);
                                                    } else if ("WORK".equalsIgnoreCase(a4)) {
                                                        contentValues7.put("data2", (Integer) 2);
                                                    } else if ("OTHER".equalsIgnoreCase(a4)) {
                                                        contentValues7.put("data2", (Integer) 3);
                                                    }
                                                    arrayList.add(contentValues7);
                                                } else {
                                                    str = str7;
                                                    str2 = str9;
                                                    if (i6 == 6 && !z2) {
                                                        ContentValues contentValues8 = new ContentValues();
                                                        String str10 = str;
                                                        contentValues8.put(str10, "vnd.android.cursor.item/organization");
                                                        int i7 = i5;
                                                        while (i7 < arrayList6.size()) {
                                                            ArrayList arrayList8 = arrayList6;
                                                            mm mmVar3 = (mm) arrayList8.get(i7);
                                                            int i8 = i7;
                                                            if (mmVar3.c == 6) {
                                                                String a5 = mmVar3.a(true);
                                                                if ("ORG".equalsIgnoreCase(a5)) {
                                                                    String[] b3 = mmVar3.b();
                                                                    if (b3.length != 0) {
                                                                        str3 = str10;
                                                                        if (b3.length >= 1) {
                                                                            contentValues8.put(str2, b3[0]);
                                                                        }
                                                                        if (b3.length >= 2) {
                                                                            contentValues8.put("data5", b3[1]);
                                                                        }
                                                                    }
                                                                } else {
                                                                    str3 = str10;
                                                                    if ("TITLE".equalsIgnoreCase(a5)) {
                                                                        contentValues8.put("data4", mmVar3.c(false));
                                                                    } else if ("ROLE".equalsIgnoreCase(a5)) {
                                                                        contentValues8.put("data4", mmVar3.c(false));
                                                                    }
                                                                }
                                                                String a6 = mmVar3.a(true);
                                                                if ("WORK".equalsIgnoreCase(a6)) {
                                                                    contentValues8.put("data2", (Integer) 1);
                                                                } else if ("OTHER".equalsIgnoreCase(a6)) {
                                                                    contentValues8.put("data2", (Integer) 2);
                                                                }
                                                                i7 = i8 + 1;
                                                                arrayList6 = arrayList8;
                                                                str10 = str3;
                                                            }
                                                            str3 = str10;
                                                            i7 = i8 + 1;
                                                            arrayList6 = arrayList8;
                                                            str10 = str3;
                                                        }
                                                        str = str10;
                                                        arrayList2 = arrayList6;
                                                        arrayList.add(contentValues8);
                                                        z = true;
                                                        i4 = i5 + 1;
                                                        arrayList5 = arrayList;
                                                        arrayList4 = arrayList2;
                                                        intent = intent2;
                                                        num10 = num2;
                                                        num7 = num;
                                                        num8 = num3;
                                                        num9 = num4;
                                                        str5 = str;
                                                        str4 = str2;
                                                        num11 = num5;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    arrayList2 = arrayList6;
                                }
                            }
                            z = z2;
                            i4 = i5 + 1;
                            arrayList5 = arrayList;
                            arrayList4 = arrayList2;
                            intent = intent2;
                            num10 = num2;
                            num7 = num;
                            num8 = num3;
                            num9 = num4;
                            str5 = str;
                            str4 = str2;
                            num11 = num5;
                        }
                        Intent intent3 = intent;
                        intent3.putExtra("finishActivityOnSaveCompleted", true);
                        intent3.putParcelableArrayListExtra("data", arrayList5);
                        try {
                            rh8Var2.r1.getParentActivity().startActivity(intent3);
                            rh8Var2.dismiss();
                            return;
                        } catch (Exception e) {
                            ug4.g(e, true);
                            return;
                        }
                    }
                }
        }
    }

    public jl0(View.OnCreateContextMenuListener onCreateContextMenuListener, byte b) {
        this.a = b;
        this.b = onCreateContextMenuListener;
    }
}
