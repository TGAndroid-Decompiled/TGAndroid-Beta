package defpackage;

import android.content.pm.ShortcutManager;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.OnFailureListener;
import java.io.FileNotFoundException;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_bots;
public final class vka implements ed, mhc, xtb, ytb, upa, OnFailureListener, uhc, Vector.TLDeserializer {
    public final byte a;

    public static ShortcutManager b(Object obj) {
        return (ShortcutManager) obj;
    }

    public static Class h() {
        return ShortcutManager.class;
    }

    public static void i(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static void j(Object obj, String str) {
        throw new FileNotFoundException(str + obj);
    }

    public static void k(Throwable th) {
        throw new IllegalStateException(th);
    }

    @Override
    public final void a(int i, View view) {
        ((h2b) view).setColor(i);
    }

    @Override
    public final float d(RecyclerView recyclerView) {
        return wpa.j(recyclerView);
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 20:
                return TLRPC.AttachMenuPeerType.TLdeserialize(inputSerializedData, i, z);
            case 21:
                return TLRPC.TL_attachMenuBotIcon.TLdeserialize(inputSerializedData, i, z);
            case 22:
                return TLRPC.TL_attachMenuBotIconColor.TLdeserialize(inputSerializedData, i, z);
            case 23:
                return TLRPC.AttachMenuBot.TLdeserialize(inputSerializedData, i, z);
            case 24:
                return TLRPC.User.TLdeserialize(inputSerializedData, i, z);
            case 25:
                return TLRPC.RestrictionReason.TLdeserialize(inputSerializedData, i, z);
            case 26:
                return TLRPC.TL_username.TLdeserialize(inputSerializedData, i, z);
            case 27:
                return TL_bots.BotInfo.TLdeserialize(inputSerializedData, i, z);
            case 28:
                return TLRPC.TL_messageRange.TLdeserialize(inputSerializedData, i, z);
            default:
                return TLRPC.TL_channelAdminLogEvent.TLdeserialize(inputSerializedData, i, z);
        }
    }

    @Override
    public final int e(View view) {
        return ((h2b) view).y;
    }

    @Override
    public final RecyclerView f(View view) {
        return ((i4b) view).a;
    }

    @Override
    public final Object g(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        switch (this.a) {
            case 5:
                if (num.intValue() == 0) {
                    return ve6.G(num2.intValue(), "MaximumReactionsValue", new Object[0]);
                }
                return String.valueOf(num2);
            default:
                if (num.intValue() == 0) {
                    if (num2.intValue() == 0) {
                        return ve6.M0(2131748551, null);
                    }
                    return ve6.H(',', "Stars", num2.intValue());
                }
                return String.valueOf(num2);
        }
    }

    @Override
    public final void p(RecyclerView recyclerView) {
        mm9.d(recyclerView);
    }

    @Override
    public final void r(hd hdVar, int i) {
        switch (this.a) {
            case 0:
                hdVar.dismiss();
                return;
            case 7:
                wza.b2(new scc(6, null));
                return;
            default:
                hdVar.dismiss();
                return;
        }
    }

    public vka(byte b) {
        this.a = b;
    }

    @Override
    public final void onFailure(Exception exc) {
    }
}
