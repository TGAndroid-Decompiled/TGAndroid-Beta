package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class oud extends TLObject {
    public String address;
    public long balance;
    public wud bg_nft_item;
    public int flags;
    public long monthly_profit;
    public long staked_balance;
    public ArrayList<pud> stickers = new ArrayList<>();

    public static oud a(InputSerializedData inputSerializedData, int i, boolean z) {
        oud oudVar;
        if (i != -1898953807) {
            if (i != 545746145) {
                oudVar = null;
            } else {
                oudVar = new oud();
            }
        } else {
            oudVar = new oud();
        }
        return (oud) TLObject.TLdeserialize("wallet.Card", oudVar, inputSerializedData, i, z);
    }
}
