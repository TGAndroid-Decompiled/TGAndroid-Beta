package defpackage;

import android.text.TextUtils;
import android.util.Base64;
import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
public abstract class pc {
    public static final LongSparseArray a = new LongSparseArray();
    public static final LongSparseArray b = new LongSparseArray();

    public static TL_aicompose.AiComposeTone a(int i, TL_aicompose.InputAiComposeTone inputAiComposeTone) {
        if (inputAiComposeTone != null) {
            ArrayList arrayList = li7.s1(i).Q1().b;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj;
                if ((inputAiComposeTone instanceof TL_aicompose.inputAiComposeToneID) && (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) && ((TL_aicompose.inputAiComposeToneID) inputAiComposeTone).id == ((TL_aicompose.TL_aiComposeTone) aiComposeTone).id) {
                    return aiComposeTone;
                }
                if ((inputAiComposeTone instanceof TL_aicompose.inputAiComposeToneSlug) && (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) && TextUtils.equals(((TL_aicompose.inputAiComposeToneSlug) inputAiComposeTone).slug, ((TL_aicompose.TL_aiComposeTone) aiComposeTone).slug)) {
                    return aiComposeTone;
                }
                if ((inputAiComposeTone instanceof TL_aicompose.inputAiComposeToneDefault) && (aiComposeTone instanceof TL_aicompose.TL_aiComposeToneDefault) && TextUtils.equals(((TL_aicompose.inputAiComposeToneDefault) inputAiComposeTone).tone, ((TL_aicompose.TL_aiComposeToneDefault) aiComposeTone).tone)) {
                    return aiComposeTone;
                }
            }
            return null;
        }
        return null;
    }

    public static oc b(int i, long j) {
        String str;
        oc ocVar;
        oc ocVar2;
        String str2;
        int i2;
        String str3;
        if (j == 0) {
            return null;
        }
        if (!fi3.B(j)) {
            rx6 d0 = rx6.d0(i);
            d0.k();
            TL_aicompose.inputAiComposeStyle inputaicomposestyle = (TL_aicompose.inputAiComposeStyle) d0.r1.f(j);
            if (inputaicomposestyle != null) {
                ?? obj = new Object();
                if (TextUtils.isEmpty(inputaicomposestyle.to_lang)) {
                    str2 = null;
                } else {
                    str2 = inputaicomposestyle.to_lang;
                }
                obj.c = str2;
                TL_aicompose.InputAiComposeTone d = d(inputaicomposestyle.tone);
                obj.d = d;
                obj.b = inputaicomposestyle.emojify;
                if (obj.c != null) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                obj.f = i2;
                TL_aicompose.AiComposeTone a2 = a(i, d);
                if (a2 != null && !TextUtils.isEmpty(a2.title)) {
                    str3 = a2.title;
                } else {
                    str3 = null;
                }
                String str4 = obj.c;
                if (str4 != null) {
                    String A0 = xbc.A0(xbc.F0(str4, null, null, false));
                    if (str3 != null) {
                        A0 = ah4.y(str3, " ", A0);
                    }
                    obj.e = A0;
                } else {
                    if (str3 == null) {
                        str3 = jh6.M0(2131754960, null);
                    }
                    obj.e = str3;
                }
                if (obj.b) {
                    obj.e = j10.k(new StringBuilder(), obj.e, " + Emoji");
                }
                return obj;
            }
        }
        LongSparseArray longSparseArray = a;
        long j2 = (j << 3) + i;
        LongSparseArray longSparseArray2 = b;
        if (longSparseArray2.get(j2) != null) {
            ocVar2 = (oc) longSparseArray.get(j2);
        } else {
            String string = a.b.getSharedPreferences("anim_ai_always", 0).getString(c(i, j), null);
            if (string != null) {
                try {
                    SerializedData serializedData = new SerializedData(Base64.decode(string, 2));
                    ?? obj2 = new Object();
                    serializedData.readInt32(false);
                    obj2.f = serializedData.readInt32(false);
                    obj2.a = serializedData.readBool(false);
                    obj2.b = serializedData.readBool(false);
                    if (serializedData.readBool(false)) {
                        str = serializedData.readString(false);
                    } else {
                        str = null;
                    }
                    obj2.c = str;
                    obj2.e = serializedData.readString(false);
                    if (serializedData.readBool(false)) {
                        obj2.d = TL_aicompose.InputAiComposeTone.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                    }
                    serializedData.cleanup();
                    ocVar = obj2;
                } catch (Throwable unused) {
                }
                longSparseArray.put(j2, ocVar);
                longSparseArray2.put(j2, Boolean.TRUE);
                ocVar2 = ocVar;
            }
            ocVar = null;
            longSparseArray.put(j2, ocVar);
            longSparseArray2.put(j2, Boolean.TRUE);
            ocVar2 = ocVar;
        }
        if (ocVar2 == null) {
            return null;
        }
        if (!ocVar2.a && !fi3.B(j)) {
            return null;
        }
        return ocVar2;
    }

    public static String c(int i, long j) {
        return i + "_" + j;
    }

    public static TL_aicompose.InputAiComposeTone d(TL_aicompose.InputAiComposeTone inputAiComposeTone) {
        if (((inputAiComposeTone instanceof TL_aicompose.inputAiComposeToneDefault) && TextUtils.isEmpty(((TL_aicompose.inputAiComposeToneDefault) inputAiComposeTone).tone)) || (inputAiComposeTone instanceof TL_aicompose.inputAiComposeToneSingleUse)) {
            return null;
        }
        return inputAiComposeTone;
    }

    public static void e(int i, long j, oc ocVar) {
        boolean z;
        oc ocVar2;
        boolean z2;
        TL_aicompose.inputAiComposeStyle inputaicomposestyle;
        TL_aicompose.inputAiComposeStyle inputaicomposestyle2;
        String str;
        if (j != 0) {
            boolean z3 = true;
            if (ocVar != null && (ocVar.a || fi3.B(j))) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                ocVar2 = ocVar;
            } else {
                ocVar2 = null;
            }
            LongSparseArray longSparseArray = a;
            LongSparseArray longSparseArray2 = b;
            long j2 = (j << 3) + i;
            if (ocVar2 != null || longSparseArray2.get(j2) == null || longSparseArray.get(j2) != null) {
                longSparseArray.put(j2, ocVar2);
                longSparseArray2.put(j2, Boolean.TRUE);
                if (ocVar2 == null) {
                    a.b.getSharedPreferences("anim_ai_always", 0).edit().remove(c(i, j)).apply();
                } else {
                    SerializedData serializedData = new SerializedData();
                    serializedData.writeInt32(1);
                    serializedData.writeInt32(ocVar2.f);
                    serializedData.writeBool(ocVar2.a);
                    serializedData.writeBool(ocVar2.b);
                    if (ocVar2.c != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    serializedData.writeBool(z2);
                    String str2 = ocVar2.c;
                    if (str2 != null) {
                        serializedData.writeString(str2);
                    }
                    String str3 = ocVar2.e;
                    if (str3 == null) {
                        str3 = "";
                    }
                    serializedData.writeString(str3);
                    TL_aicompose.InputAiComposeTone d = d(ocVar2.d);
                    if (d == null) {
                        z3 = false;
                    }
                    serializedData.writeBool(z3);
                    if (d != null) {
                        d.serializeToStream(serializedData);
                    }
                    a.b.getSharedPreferences("anim_ai_always", 0).edit().putString(c(i, j), Base64.encodeToString(serializedData.toByteArray(), 2)).apply();
                    serializedData.cleanup();
                }
            }
            if (!fi3.B(j)) {
                rx6 d0 = rx6.d0(i);
                if (ocVar != null && !z) {
                    inputaicomposestyle = new TL_aicompose.inputAiComposeStyle();
                    inputaicomposestyle.tone = d(ocVar.d);
                    if (TextUtils.isEmpty(ocVar.c)) {
                        str = null;
                    } else {
                        str = ocVar.c;
                    }
                    inputaicomposestyle.to_lang = str;
                    inputaicomposestyle.emojify = ocVar.b;
                } else {
                    inputaicomposestyle = null;
                }
                if (!fi3.B(j)) {
                    TLRPC.InputPeer j1 = d0.getMessagesController().j1(j);
                    d0.k();
                    TL_aicompose.inputAiComposeStyle inputaicomposestyle3 = (TL_aicompose.inputAiComposeStyle) d0.r1.f(j);
                    if (rx6.A0(inputaicomposestyle)) {
                        inputaicomposestyle2 = null;
                    } else {
                        inputaicomposestyle2 = inputaicomposestyle;
                    }
                    if (!rx6.j(inputaicomposestyle3, inputaicomposestyle2)) {
                        d0.G1(j, inputaicomposestyle2);
                        TL_aicompose.setChatStyle setchatstyle = new TL_aicompose.setChatStyle();
                        setchatstyle.peer = j1;
                        setchatstyle.style = inputaicomposestyle2;
                        d0.getConnectionsManager().sendRequestTyped(setchatstyle, new sc((byte) 0), new fo3(d0, j, inputaicomposestyle2, inputaicomposestyle3));
                    }
                }
            }
        }
    }
}
