package defpackage;

import org.telegram.tgnet.TLObject;
public abstract class ogd extends TLObject {
    public String beginning;
    public String email_pattern;
    public boolean google_signin_allowed;
    public int length;
    public int next_phone_login_date;
    public byte[] nonce;
    public String pattern;
    public String prefix;
    public int reset_available_period;
    public int reset_pending_date;
    public String url;
    public boolean verifiedFirebase;
}
