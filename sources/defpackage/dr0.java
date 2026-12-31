package defpackage;

import android.text.style.ClickableSpan;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLEnumObject;
public final class dr0 implements rjf {
    public final byte a;

    public dr0(byte b) {
        this.a = b;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                jxb jxbVar = (jxb) obj2;
                return;
            case 1:
                ArrayList arrayList = (ArrayList) obj;
                kgf kgfVar = (kgf) obj2;
                ArrayList p = ecf.p();
                int size = p.size();
                int i = 0;
                while (i < size) {
                    Object obj3 = p.get(i);
                    i++;
                    int i2 = rs0.b;
                    aff M = aff.M(rs0.class);
                    M.H = (xbf) obj3;
                    arrayList.add(M);
                }
                return;
            case 2:
                g8d g8dVar = (g8d) obj;
                jxb jxbVar2 = (jxb) obj2;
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

    public dr0(Object obj, byte b) {
        this.a = b;
    }
}
