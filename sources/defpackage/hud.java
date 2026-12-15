package defpackage;
public abstract class hud {
    public static final yb4 a;
    public static final yb4 b;
    public static final yb4 c;
    public static final yb4 d;
    public static final yb4[] e;

    static {
        yb4 yb4Var = new yb4("client_side_logging", 1L);
        yb4 yb4Var2 = new yb4("cxless_client_minimal", 1L);
        a = yb4Var2;
        yb4 yb4Var3 = new yb4("cxless_caf_control", 1L);
        yb4 yb4Var4 = new yb4("module_flag_control", 1L);
        b = yb4Var4;
        yb4 yb4Var5 = new yb4("discovery_hint_supply", 1L);
        yb4 yb4Var6 = new yb4("relay_casting_set_active_account", 1L);
        yb4 yb4Var7 = new yb4("analytics_proto_enum_translation", 1L);
        c = yb4Var7;
        yb4 yb4Var8 = new yb4("integer_to_integer_map", 1L);
        d = yb4Var8;
        e = new yb4[]{yb4Var, yb4Var2, yb4Var3, yb4Var4, yb4Var5, yb4Var6, yb4Var7, yb4Var8, new yb4("relay_casting_set_remote_casting_mode", 1L), new yb4("get_relay_access_token", 1L), new yb4("get_cast_settings", 1L), new yb4("set_bundle_setting", 1L), new yb4("get_client_updated_info", 1L)};
    }
}
