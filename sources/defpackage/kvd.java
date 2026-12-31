package defpackage;

import android.text.TextUtils;
import android.util.SparseArray;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.a;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
public abstract class kvd {
    public static void a(fac facVar) {
        mfc mfcVar = facVar.media;
        if (mfcVar != null) {
            facVar.ttl = mfcVar.ttl_seconds;
            if (!TextUtils.isEmpty(mfcVar.captionLegacy)) {
                facVar.message = facVar.media.captionLegacy;
            }
        }
    }

    public static void b(defpackage.fac r11, org.telegram.tgnet.AbstractSerializedData r12, long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kvd.b(fac, org.telegram.tgnet.AbstractSerializedData, long):void");
    }

    public static void c(fac facVar, OutputSerializedData outputSerializedData) {
        HashMap<String, String> hashMap;
        String str;
        HashMap<String, String> hashMap2;
        a.l();
        boolean z = true;
        if (!(facVar instanceof TLRPC.TL_message_secret) && !(facVar instanceof TLRPC.TL_message_secret_layer72)) {
            if (!TextUtils.isEmpty(facVar.attachPath)) {
                str = facVar.attachPath;
            } else {
                str = " ";
            }
            if (facVar.legacy) {
                HashMap<String, String> hashMap3 = facVar.params;
                if (hashMap3 == null) {
                    hashMap3 = new HashMap<>();
                    facVar.params = hashMap3;
                }
                facVar.layer = 240;
                hashMap3.put("legacy_layer", "240");
            }
            SparseArray<String> sparseArray = facVar.pollMediaAttachPaths;
            if (sparseArray != null && sparseArray.size() > 0 && (facVar.media instanceof hgc)) {
                if (facVar.params == null) {
                    facVar.params = new HashMap<>();
                }
                int size = facVar.pollMediaAttachPaths.size();
                for (int i = 0; i < size; i++) {
                    int keyAt = facVar.pollMediaAttachPaths.keyAt(i);
                    facVar.params.put("poll_attach_path_at_" + keyAt, facVar.pollMediaAttachPaths.valueAt(i));
                }
            } else {
                z = false;
            }
            if ((facVar.id < 0 || facVar.send_state == 3 || facVar.legacy || z) && (hashMap2 = facVar.params) != null && hashMap2.size() > 0) {
                for (Map.Entry<String, String> entry : facVar.params.entrySet()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(entry.getKey());
                    sb.append("|=|");
                    str = zo6.q(entry.getValue(), "||", str, sb);
                }
                str = c50.i("||", str);
            }
            if (z) {
                str = c50.i("poll_with_media=", str);
            }
            outputSerializedData.writeString(str);
            if ((facVar.flags & 4) != 0 && facVar.id < 0) {
                outputSerializedData.writeInt32(facVar.fwd_msg_id);
                return;
            }
            return;
        }
        String str2 = facVar.attachPath;
        if (str2 == null) {
            str2 = "";
        }
        if (facVar.send_state == 1 && (hashMap = facVar.params) != null && hashMap.size() > 0) {
            for (Map.Entry<String, String> entry2 : facVar.params.entrySet()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(entry2.getKey());
                sb2.append("|=|");
                str2 = zo6.q(entry2.getValue(), "||", str2, sb2);
            }
            str2 = "||".concat(str2);
        }
        outputSerializedData.writeString(str2);
    }
}
