package defpackage;

import android.text.style.ClickableSpan;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLRPC;
public final class lr0 implements w7f {
    public final byte a;

    public lr0(byte b) {
        this.a = b;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                return;
            case 1:
                ArrayList arrayList = (ArrayList) obj;
                o4f o4fVar = (o4f) obj2;
                ArrayList n = i0f.n();
                int size = n.size();
                int i = 0;
                while (i < size) {
                    Object obj3 = n.get(i);
                    i++;
                    int i2 = ct0.b;
                    d3f M = d3f.M(ct0.class);
                    M.H = (a0f) obj3;
                    arrayList.add(M);
                }
                return;
            case 2:
                ezc ezcVar = (ezc) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                return;
            case 3:
                ClickableSpan clickableSpan = (ClickableSpan) obj;
                TextView textView = (TextView) obj2;
                return;
            default:
                Boolean bool = (Boolean) obj;
                HashSet<Long> hashSet = (HashSet) obj2;
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    sharedInstance.convertToConferenceCall(bool.booleanValue(), hashSet);
                    return;
                }
                return;
        }
    }

    public lr0(Object obj, byte b) {
        this.a = b;
    }
}
